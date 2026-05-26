/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.ofbiz.event.impl;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.ofbiz.event.DomainEvent;
import org.apache.ofbiz.event.DomainEventPublisher;
import org.apache.ofbiz.event.DomainEventSubscriber;

/**
 * In-process synchronous implementation of {@link DomainEventPublisher}.
 *
 * <p>Events are dispatched to subscribers on the same thread that
 * publishes the event. This provides a simple, transaction-safe
 * default that can later be replaced with an asynchronous
 * implementation backed by a message broker.</p>
 *
 * <p>This class is thread-safe. Subscribers are stored in
 * {@link CopyOnWriteArrayList} instances so that iteration during
 * publish does not conflict with concurrent subscribe/unsubscribe
 * calls.</p>
 */
public class SynchronousDomainEventPublisher implements DomainEventPublisher {

    private static final Logger LOGGER =
            Logger.getLogger(SynchronousDomainEventPublisher.class.getName());

    private static final SynchronousDomainEventPublisher INSTANCE =
            new SynchronousDomainEventPublisher();

    private final ConcurrentHashMap<Class<? extends DomainEvent>,
            CopyOnWriteArrayList<DomainEventSubscriber<? extends DomainEvent>>> subscribers =
            new ConcurrentHashMap<>();

    private SynchronousDomainEventPublisher() { }

    public static SynchronousDomainEventPublisher getInstance() {
        return INSTANCE;
    }

    @Override
    public void publish(DomainEvent event) {
        if (event == null) {
            return;
        }

        Class<?> eventClass = event.getClass();
        while (eventClass != null && DomainEvent.class.isAssignableFrom(eventClass)) {
            @SuppressWarnings("unchecked")
            Class<? extends DomainEvent> key = (Class<? extends DomainEvent>) eventClass;
            List<DomainEventSubscriber<? extends DomainEvent>> subs = subscribers.get(key);
            if (subs != null) {
                for (DomainEventSubscriber<? extends DomainEvent> subscriber : subs) {
                    try {
                        @SuppressWarnings("unchecked")
                        DomainEventSubscriber<DomainEvent> typed =
                                (DomainEventSubscriber<DomainEvent>) subscriber;
                        typed.onEvent(event);
                    } catch (Exception e) {
                        LOGGER.log(Level.SEVERE,
                                "Error dispatching event " + event.getEventType()
                                        + " to subscriber " + subscriber.getClass().getName(), e);
                    }
                }
            }
            eventClass = eventClass.getSuperclass();
        }
    }

    @Override
    public <T extends DomainEvent> void subscribe(Class<T> eventType,
            DomainEventSubscriber<T> subscriber) {
        subscribers.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>())
                .add(subscriber);
    }

    @Override
    public <T extends DomainEvent> void unsubscribe(Class<T> eventType,
            DomainEventSubscriber<T> subscriber) {
        CopyOnWriteArrayList<DomainEventSubscriber<? extends DomainEvent>> subs =
                subscribers.get(eventType);
        if (subs != null) {
            subs.remove(subscriber);
        }
    }
}
