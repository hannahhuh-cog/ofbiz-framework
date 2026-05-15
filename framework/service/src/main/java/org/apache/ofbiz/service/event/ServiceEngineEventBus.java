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

import java.util.HashMap;
import java.util.Map;

import org.apache.ofbiz.base.util.Debug;
import org.apache.ofbiz.service.LocalDispatcher;

/**
 * Bridges domain events to OFBiz service calls.
 *
 * <p>This implementation translates domain events into OFBiz service invocations,
 * enabling gradual migration from SECA-based event handling to the domain event
 * bus. Each domain event type can be mapped to one or more OFBiz service names.</p>
 *
 * <p>Usage: register event-type-to-service mappings, then subscribe this bridge
 * to the {@link DomainEventBus}. When a matching domain event is published, the
 * configured OFBiz service is invoked asynchronously via the dispatcher.</p>
 */
public class ServiceEngineEventBus implements DomainEventSubscriber {

    private static final String MODULE = ServiceEngineEventBus.class.getName();

    private final LocalDispatcher dispatcher;
    private final Map<String, String> eventTypeToService = new HashMap<>();

    public ServiceEngineEventBus(LocalDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    /**
     * Registers a mapping from a domain event type to an OFBiz service name.
     *
     * @param eventType   the domain event type
     * @param serviceName the OFBiz service to invoke
     */
    public void registerMapping(String eventType, String serviceName) {
        eventTypeToService.put(eventType, serviceName);
        Debug.logInfo("Mapped domain event '" + eventType
                + "' to service '" + serviceName + "'", MODULE);
    }

    @Override
    public void onEvent(DomainEvent event) {
        String serviceName = eventTypeToService.get(event.getEventType());
        if (serviceName == null) {
            return;
        }
        try {
            Map<String, Object> context = new HashMap<>(event.getPayload());
            context.put("domainEventType", event.getEventType());
            context.put("domainEventTimestamp", event.getTimestamp().toString());
            dispatcher.runAsync(serviceName, context);
        } catch (Exception e) {
            Debug.logError(e, "Failed to dispatch domain event '"
                    + event.getEventType() + "' to service '"
                    + serviceName + "'", MODULE);
        }
    }
}
