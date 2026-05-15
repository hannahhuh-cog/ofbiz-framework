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
package org.apache.ofbiz.party.api.dto;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Data transfer object for the PartyGroup entity.
 *
 * <p>Extends {@link PartyDTO} with party-group-specific fields from
 * {@code applications/datamodel/entitydef/party-entitymodel.xml}
 * entity {@code PartyGroup}.</p>
 */
public class PartyGroupDTO extends PartyDTO {

    private static final long serialVersionUID = 1L;

    private final String groupName;
    private final String groupNameLocal;
    private final String officeSiteName;
    private final BigDecimal annualRevenue;
    private final Long numEmployees;
    private final String tickerSymbol;
    private final String comments;
    private final String logoImageUrl;

    @SuppressWarnings("ParameterNumber")
    public PartyGroupDTO(String partyId, String partyTypeId, String externalId,
                         String preferredCurrencyUomId, String description, String statusId,
                         Instant createdDate, String createdByUserLogin,
                         Instant lastModifiedDate, String lastModifiedByUserLogin,
                         String dataSourceId, String isUnread,
                         String groupName, String groupNameLocal, String officeSiteName,
                         BigDecimal annualRevenue, Long numEmployees, String tickerSymbol,
                         String comments, String logoImageUrl) {
        super(partyId, partyTypeId, externalId, preferredCurrencyUomId, description,
                statusId, createdDate, createdByUserLogin, lastModifiedDate,
                lastModifiedByUserLogin, dataSourceId, isUnread);
        this.groupName = groupName;
        this.groupNameLocal = groupNameLocal;
        this.officeSiteName = officeSiteName;
        this.annualRevenue = annualRevenue;
        this.numEmployees = numEmployees;
        this.tickerSymbol = tickerSymbol;
        this.comments = comments;
        this.logoImageUrl = logoImageUrl;
    }

    public String getGroupName() {
        return groupName;
    }

    public String getGroupNameLocal() {
        return groupNameLocal;
    }

    public String getOfficeSiteName() {
        return officeSiteName;
    }

    public BigDecimal getAnnualRevenue() {
        return annualRevenue;
    }

    public Long getNumEmployees() {
        return numEmployees;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public String getComments() {
        return comments;
    }

    public String getLogoImageUrl() {
        return logoImageUrl;
    }

    @Override
    public String toString() {
        return "PartyGroupDTO[partyId=" + getPartyId() + ", groupName=" + groupName + "]";
    }
}
