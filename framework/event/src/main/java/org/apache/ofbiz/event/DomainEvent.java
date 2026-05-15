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

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

/**
 * Base class for all domain events in the OFBiz decoupled architecture.
 *
 * <p>Domain events represent something that happened in a bounded context
 * (module) that other modules may be interested in. They replace direct
 * cross-module SECA triggers with a loosely coupled publish/subscribe
 * mechanism.</p>
 */
public abstract class DomainEvent implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String eventId;
    private final Instant occurredOn;
    private final String sourceModule;

    protected DomainEvent(String sourceModule) {
        this.eventId = UUID.randomUUID().toString();
        this.occurredOn = Instant.now();
        this.sourceModule = sourceModule;
    }

    /** Unique identifier for this event instance. */
    public String getEventId() {
        return eventId;
    }

    /** Timestamp when the event occurred. */
    public Instant getOccurredOn() {
        return occurredOn;
    }

    /** The module that produced this event (e.g. "party", "order"). */
    public String getSourceModule() {
        return sourceModule;
    }

    /** Returns the event type name, defaults to the simple class name. */
    public String getEventType() {
        return getClass().getSimpleName();
    }

    @Override
    public String toString() {
        return getEventType() + "[id=" + eventId + ", module=" + sourceModule
                + ", at=" + occurredOn + "]";
    }
}
