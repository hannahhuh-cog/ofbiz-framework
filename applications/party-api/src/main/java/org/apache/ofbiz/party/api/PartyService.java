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
package org.apache.ofbiz.party.api;

import java.util.List;
import java.util.Map;

import org.apache.ofbiz.party.api.dto.PartyDTO;
import org.apache.ofbiz.party.api.dto.PartyGroupDTO;
import org.apache.ofbiz.party.api.dto.PersonDTO;

/**
 * Service interface for Party CRUD operations.
 *
 * <p>Extracted from {@code org.apache.ofbiz.party.party.PartyServices}.
 * Implementations bridge the OFBiz service-engine layer to this
 * technology-neutral contract.</p>
 */
public interface PartyService {

    /**
     * Creates a new Person party.
     *
     * @param person the person data
     * @return the assigned partyId
     */
    String createPerson(PersonDTO person);

    /**
     * Updates an existing Person party.
     *
     * @param person the updated person data (partyId must be set)
     */
    void updatePerson(PersonDTO person);

    /**
     * Retrieves a Person by partyId.
     *
     * @param partyId the party identifier
     * @return the person data, or {@code null} if not found
     */
    PersonDTO getPerson(String partyId);

    /**
     * Creates a new PartyGroup.
     *
     * @param partyGroup the party group data
     * @return the assigned partyId
     */
    String createPartyGroup(PartyGroupDTO partyGroup);

    /**
     * Updates an existing PartyGroup.
     *
     * @param partyGroup the updated party group data (partyId must be set)
     */
    void updatePartyGroup(PartyGroupDTO partyGroup);

    /**
     * Sets the status of a party.
     *
     * @param partyId the party identifier
     * @param statusId the new status identifier
     */
    void setPartyStatus(String partyId, String statusId);

    /**
     * Finds parties matching the given criteria.
     *
     * @param criteria a map of field names to values used as search filters
     * @return a list of matching parties (may be empty, never {@code null})
     */
    List<PartyDTO> findParty(Map<String, String> criteria);

    /**
     * Looks up a party by its identifier.
     *
     * @param partyId the party identifier
     * @return the party data, or {@code null} if not found
     */
    PartyDTO findPartyById(String partyId);
}
