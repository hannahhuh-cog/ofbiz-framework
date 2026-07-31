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

import java.io.Serializable;
import java.time.Instant;

/**
 * Data transfer object for the Party entity.
 *
 * <p>Fields correspond to {@code applications/datamodel/entitydef/party-entitymodel.xml}
 * entity {@code Party}. This DTO is immutable and uses only JDK types.</p>
 */
public class PartyDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String partyId;
    private final String partyTypeId;
    private final String externalId;
    private final String preferredCurrencyUomId;
    private final String description;
    private final String statusId;
    private final Instant createdDate;
    private final String createdByUserLogin;
    private final Instant lastModifiedDate;
    private final String lastModifiedByUserLogin;
    private final String dataSourceId;
    private final String isUnread;

    public PartyDTO(String partyId, String partyTypeId, String externalId,
                    String preferredCurrencyUomId, String description, String statusId,
                    Instant createdDate, String createdByUserLogin,
                    Instant lastModifiedDate, String lastModifiedByUserLogin,
                    String dataSourceId, String isUnread) {
        this.partyId = partyId;
        this.partyTypeId = partyTypeId;
        this.externalId = externalId;
        this.preferredCurrencyUomId = preferredCurrencyUomId;
        this.description = description;
        this.statusId = statusId;
        this.createdDate = createdDate;
        this.createdByUserLogin = createdByUserLogin;
        this.lastModifiedDate = lastModifiedDate;
        this.lastModifiedByUserLogin = lastModifiedByUserLogin;
        this.dataSourceId = dataSourceId;
        this.isUnread = isUnread;
    }

    public String getPartyId() {
        return partyId;
    }

    public String getPartyTypeId() {
        return partyTypeId;
    }

    public String getExternalId() {
        return externalId;
    }

    public String getPreferredCurrencyUomId() {
        return preferredCurrencyUomId;
    }

    public String getDescription() {
        return description;
    }

    public String getStatusId() {
        return statusId;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public String getCreatedByUserLogin() {
        return createdByUserLogin;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public String getLastModifiedByUserLogin() {
        return lastModifiedByUserLogin;
    }

    public String getDataSourceId() {
        return dataSourceId;
    }

    public String getIsUnread() {
        return isUnread;
    }

    @Override
    public String toString() {
        return "PartyDTO[partyId=" + partyId + ", partyTypeId=" + partyTypeId
                + ", statusId=" + statusId + "]";
    }
}
