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
 * Published when a new party relationship is created.
 */
public class PartyRelationshipCreated extends DomainEvent {

    private static final long serialVersionUID = 1L;

    private final String partyIdFrom;
    private final String partyIdTo;
    private final String roleTypeIdFrom;
    private final String roleTypeIdTo;

    public PartyRelationshipCreated(String partyIdFrom, String partyIdTo,
                                    String roleTypeIdFrom, String roleTypeIdTo) {
        super("party");
        this.partyIdFrom = partyIdFrom;
        this.partyIdTo = partyIdTo;
        this.roleTypeIdFrom = roleTypeIdFrom;
        this.roleTypeIdTo = roleTypeIdTo;
    }

    public String getPartyIdFrom() {
        return partyIdFrom;
    }

    public String getPartyIdTo() {
        return partyIdTo;
    }

    public String getRoleTypeIdFrom() {
        return roleTypeIdFrom;
    }

    public String getRoleTypeIdTo() {
        return roleTypeIdTo;
    }
}
