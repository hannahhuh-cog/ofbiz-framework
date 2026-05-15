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
package org.apache.ofbiz.humanres.api.dto;

import java.io.Serializable;
import java.time.Instant;

/**
 * Data transfer object for the Employment entity.
 *
 * <p>Fields correspond to the {@code Employment} entity defined in
 * {@code applications/datamodel/entitydef/humanres-entitymodel.xml}.
 * This DTO is immutable and uses only JDK types.</p>
 */
public class EmploymentDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String roleTypeIdFrom;
    private final String roleTypeIdTo;
    private final String partyIdFrom;
    private final String partyIdTo;
    private final Instant fromDate;
    private final Instant thruDate;
    private final String terminationReasonId;
    private final String terminationTypeId;

    public EmploymentDTO(String roleTypeIdFrom, String roleTypeIdTo,
                         String partyIdFrom, String partyIdTo,
                         Instant fromDate, Instant thruDate,
                         String terminationReasonId, String terminationTypeId) {
        this.roleTypeIdFrom = roleTypeIdFrom;
        this.roleTypeIdTo = roleTypeIdTo;
        this.partyIdFrom = partyIdFrom;
        this.partyIdTo = partyIdTo;
        this.fromDate = fromDate;
        this.thruDate = thruDate;
        this.terminationReasonId = terminationReasonId;
        this.terminationTypeId = terminationTypeId;
    }

    public String getRoleTypeIdFrom() {
        return roleTypeIdFrom;
    }

    public String getRoleTypeIdTo() {
        return roleTypeIdTo;
    }

    public String getPartyIdFrom() {
        return partyIdFrom;
    }

    public String getPartyIdTo() {
        return partyIdTo;
    }

    public Instant getFromDate() {
        return fromDate;
    }

    public Instant getThruDate() {
        return thruDate;
    }

    public String getTerminationReasonId() {
        return terminationReasonId;
    }

    public String getTerminationTypeId() {
        return terminationTypeId;
    }

    @Override
    public String toString() {
        return "EmploymentDTO[partyIdFrom=" + partyIdFrom
                + ", partyIdTo=" + partyIdTo
                + ", fromDate=" + fromDate + "]";
    }
}
