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
package org.apache.ofbiz.event;

/**
 * Publishes domain events to registered subscribers.
 *
 * <p>Implementations may dispatch synchronously (in-process) or
 * asynchronously (via a message broker). The initial implementation
 * uses synchronous in-process dispatch.</p>
 */
public interface DomainEventPublisher {

    /**
     * Publish a domain event to all subscribers registered for its type.
     *
     * @param event the event to publish
     */
    void publish(DomainEvent event);

    /**
     * Register a subscriber for a specific event type.
     *
     * @param <T>        the event type
     * @param eventType  the class of events to subscribe to
     * @param subscriber the subscriber to notify
     */
    <T extends DomainEvent> void subscribe(Class<T> eventType, DomainEventSubscriber<T> subscriber);

    /**
     * Remove a previously registered subscriber.
     *
     * @param <T>        the event type
     * @param eventType  the class of events to unsubscribe from
     * @param subscriber the subscriber to remove
     */
    <T extends DomainEvent> void unsubscribe(Class<T> eventType, DomainEventSubscriber<T> subscriber);
}
