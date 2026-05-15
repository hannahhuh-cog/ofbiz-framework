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
package org.apache.ofbiz.service.event;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.ofbiz.base.util.Debug;

/**
 * In-memory domain event bus that manages subscriptions and dispatches events.
 *
 * <p>Supports both synchronous and asynchronous dispatch modes. The async mode
 * uses a thread pool for non-blocking event delivery. In later phases, the async
 * mode can be replaced with or supplemented by the OFBiz Service Engine's async
 * service invocation for persistence and reliability.</p>
 */
public class DomainEventBus implements DomainEventPublisher {

    private static final String MODULE = DomainEventBus.class.getName();

    /**
     * Dispatch mode for event delivery.
     */
    public enum DispatchMode {
        SYNC,
        ASYNC
    }

    private final List<DomainEventSubscriber> subscribers = new CopyOnWriteArrayList<>();
    private final DispatchMode defaultMode;
    private final ExecutorService asyncExecutor;

    public DomainEventBus() {
        this(DispatchMode.SYNC);
    }

    public DomainEventBus(DispatchMode defaultMode) {
        this.defaultMode = defaultMode;
        this.asyncExecutor = Executors.newCachedThreadPool(r -> {
            Thread t = new Thread(r, "DomainEventBus-async");
            t.setDaemon(true);
            return t;
        });
    }

    /**
     * Registers a subscriber to receive domain events.
     *
     * @param subscriber the subscriber to register
     */
    public void subscribe(DomainEventSubscriber subscriber) {
        subscribers.add(subscriber);
        Debug.logInfo("Registered domain event subscriber: "
                + subscriber.getClass().getName(), MODULE);
    }

    /**
     * Removes a subscriber from the event bus.
     *
     * @param subscriber the subscriber to remove
     */
    public void unsubscribe(DomainEventSubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void publish(DomainEvent event) {
        publish(event, defaultMode);
    }

    /**
     * Publishes an event with a specific dispatch mode.
     *
     * @param event the domain event to publish
     * @param mode  the dispatch mode (SYNC or ASYNC)
     */
    public void publish(DomainEvent event, DispatchMode mode) {
        if (Debug.verboseOn()) {
            Debug.logVerbose("Publishing domain event: " + event, MODULE);
        }
        for (DomainEventSubscriber subscriber : subscribers) {
            if (matchesFilter(subscriber, event)) {
                if (mode == DispatchMode.ASYNC) {
                    asyncExecutor.submit(() -> dispatchSafely(subscriber, event));
                } else {
                    dispatchSafely(subscriber, event);
                }
            }
        }
    }

    private boolean matchesFilter(DomainEventSubscriber subscriber, DomainEvent event) {
        String filter = subscriber.getEventTypeFilter();
        return filter == null || filter.equals(event.getEventType());
    }

    private void dispatchSafely(DomainEventSubscriber subscriber, DomainEvent event) {
        try {
            subscriber.onEvent(event);
        } catch (Exception e) {
            Debug.logError(e, "Error dispatching domain event " + event.getEventType()
                    + " to subscriber " + subscriber.getClass().getName(), MODULE);
        }
    }

    /**
     * Shuts down the async executor. Call during application shutdown.
     */
    public void shutdown() {
        asyncExecutor.shutdown();
    }
}
