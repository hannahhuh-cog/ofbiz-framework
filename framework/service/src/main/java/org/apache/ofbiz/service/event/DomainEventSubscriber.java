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

/**
 * Interface for subscribing to domain events from the event bus.
 *
 * <p>Modules implement this interface to react to events published by other
 * modules without creating direct dependencies on those modules.</p>
 */
public interface DomainEventSubscriber {

    /**
     * Handles a domain event.
     *
     * @param event the domain event to handle
     */
    void onEvent(DomainEvent event);

    /**
     * Returns the event type this subscriber is interested in.
     * Returning {@code null} means the subscriber receives all event types.
     *
     * @return the event type filter, or null for all events
     */
    default String getEventTypeFilter() {
        return null;
    }
}
