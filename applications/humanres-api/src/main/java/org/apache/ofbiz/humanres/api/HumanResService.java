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
package org.apache.ofbiz.humanres.api;

import java.util.List;
import java.util.Map;

import org.apache.ofbiz.humanres.api.dto.EmplPositionDTO;
import org.apache.ofbiz.humanres.api.dto.EmploymentDTO;

/**
 * Service interface for Human Resources operations.
 *
 * <p>Extracted from {@code org.apache.ofbiz.humanres.HumanResEvents}.
 * Implementations bridge the OFBiz service-engine layer to this
 * technology-neutral contract.</p>
 */
public interface HumanResService {

    /**
     * Retrieves the HR organisation-tree children for a given party.
     *
     * <p>Returns a list of tree-node maps suitable for building an
     * organisational hierarchy (departments, positions, employees).</p>
     *
     * @param partyId the root party identifier
     * @param onclickFunction JavaScript callback name for tree nodes
     * @param additionParam additional parameter appended to the callback
     * @param hrefString base URL for tree-node links
     * @param hrefString2 optional URL suffix for tree-node links
     * @return list of tree-node maps (may be empty, never {@code null})
     */
    List<Map<String, Object>> getChildHRCategoryTree(String partyId,
            String onclickFunction, String additionParam,
            String hrefString, String hrefString2);

    /**
     * Retrieves current employment data for a party.
     *
     * @param partyId the party identifier
     * @return the employment data, or {@code null} if not found
     */
    EmploymentDTO getCurrentEmploymentData(String partyId);

    /**
     * Retrieves an employee position by its identifier.
     *
     * @param emplPositionId the position identifier
     * @return the position data, or {@code null} if not found
     */
    EmplPositionDTO getEmplPosition(String emplPositionId);

    /**
     * Lists active employee positions for a given party (company/department).
     *
     * @param partyId the party identifier of the organisation unit
     * @return list of active positions (may be empty, never {@code null})
     */
    List<EmplPositionDTO> getEmplPositionsByParty(String partyId);
}
