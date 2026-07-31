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
package org.apache.ofbiz.party.api.event;

import org.apache.ofbiz.event.DomainEvent;

/**
 * Published when a new contact mechanism is created.
 */
public class ContactMechCreated extends DomainEvent {

    private static final long serialVersionUID = 1L;

    private final String contactMechId;
    private final String contactMechTypeId;

    public ContactMechCreated(String contactMechId, String contactMechTypeId) {
        super("party");
        this.contactMechId = contactMechId;
        this.contactMechTypeId = contactMechTypeId;
    }

    public String getContactMechId() {
        return contactMechId;
    }

    public String getContactMechTypeId() {
        return contactMechTypeId;
    }
}
