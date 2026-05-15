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
 * Data transfer object for the EmplPosition entity.
 *
 * <p>Fields correspond to the {@code EmplPosition} entity defined in
 * {@code applications/datamodel/entitydef/humanres-entitymodel.xml}.
 * This DTO is immutable and uses only JDK types.</p>
 */
public class EmplPositionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String emplPositionId;
    private final String statusId;
    private final String partyId;
    private final String budgetId;
    private final String budgetItemSeqId;
    private final String emplPositionTypeId;
    private final Instant estimatedFromDate;
    private final Instant estimatedThruDate;
    private final String salaryFlag;
    private final String exemptFlag;
    private final String fulltimeFlag;
    private final String temporaryFlag;
    private final Instant actualFromDate;
    private final Instant actualThruDate;

    public EmplPositionDTO(String emplPositionId, String statusId,
                           String partyId, String budgetId,
                           String budgetItemSeqId, String emplPositionTypeId,
                           Instant estimatedFromDate, Instant estimatedThruDate,
                           String salaryFlag, String exemptFlag,
                           String fulltimeFlag, String temporaryFlag,
                           Instant actualFromDate, Instant actualThruDate) {
        this.emplPositionId = emplPositionId;
        this.statusId = statusId;
        this.partyId = partyId;
        this.budgetId = budgetId;
        this.budgetItemSeqId = budgetItemSeqId;
        this.emplPositionTypeId = emplPositionTypeId;
        this.estimatedFromDate = estimatedFromDate;
        this.estimatedThruDate = estimatedThruDate;
        this.salaryFlag = salaryFlag;
        this.exemptFlag = exemptFlag;
        this.fulltimeFlag = fulltimeFlag;
        this.temporaryFlag = temporaryFlag;
        this.actualFromDate = actualFromDate;
        this.actualThruDate = actualThruDate;
    }

    public String getEmplPositionId() {
        return emplPositionId;
    }

    public String getStatusId() {
        return statusId;
    }

    public String getPartyId() {
        return partyId;
    }

    public String getBudgetId() {
        return budgetId;
    }

    public String getBudgetItemSeqId() {
        return budgetItemSeqId;
    }

    public String getEmplPositionTypeId() {
        return emplPositionTypeId;
    }

    public Instant getEstimatedFromDate() {
        return estimatedFromDate;
    }

    public Instant getEstimatedThruDate() {
        return estimatedThruDate;
    }

    public String getSalaryFlag() {
        return salaryFlag;
    }

    public String getExemptFlag() {
        return exemptFlag;
    }

    public String getFulltimeFlag() {
        return fulltimeFlag;
    }

    public String getTemporaryFlag() {
        return temporaryFlag;
    }

    public Instant getActualFromDate() {
        return actualFromDate;
    }

    public Instant getActualThruDate() {
        return actualThruDate;
    }

    @Override
    public String toString() {
        return "EmplPositionDTO[emplPositionId=" + emplPositionId
                + ", partyId=" + partyId
                + ", statusId=" + statusId + "]";
    }
}
