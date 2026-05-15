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

import java.time.Instant;
import java.util.Collections;
import java.util.Map;

/**
 * Base class for domain events in the OFBiz decoupled architecture.
 *
 * <p>Domain events represent significant occurrences within a bounded context
 * that other modules may need to react to. They enable loose coupling between
 * modules by replacing direct cross-module method calls with event-based
 * communication.</p>
 */
public class DomainEvent {

    private final String eventType;
    private final Instant timestamp;
    private final Map<String, Object> payload;

    public DomainEvent(String eventType, Map<String, Object> payload) {
        this.eventType = eventType;
        this.timestamp = Instant.now();
        this.payload = payload != null
                ? Collections.unmodifiableMap(payload)
                : Collections.emptyMap();
    }

    public DomainEvent(String eventType) {
        this(eventType, null);
    }

    public final String getEventType() {
        return eventType;
    }

    public final Instant getTimestamp() {
        return timestamp;
    }

    public final Map<String, Object> getPayload() {
        return payload;
    }

    @Override
    public String toString() {
        return "DomainEvent{type='" + eventType + "', timestamp=" + timestamp + '}';
    }
}
