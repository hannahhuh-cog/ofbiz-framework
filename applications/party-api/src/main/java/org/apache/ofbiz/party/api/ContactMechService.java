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

import org.apache.ofbiz.party.api.dto.ContactMechDTO;

/**
 * Service interface for contact mechanism operations.
 *
 * <p>Extracted from {@code org.apache.ofbiz.party.contact.ContactMechServices}.
 * Covers creation, update, and deletion of contact mechanisms as well as
 * party-contact-mechanism associations.</p>
 */
public interface ContactMechService {

    /**
     * Creates a new contact mechanism.
     *
     * @param contactMech the contact mechanism data
     * @return the assigned contactMechId
     */
    String createContactMech(ContactMechDTO contactMech);

    /**
     * Updates an existing contact mechanism.
     *
     * @param contactMech the updated contact mechanism data (contactMechId must be set)
     * @return the new contactMechId (OFBiz creates a new record on update)
     */
    String updateContactMech(ContactMechDTO contactMech);

    /**
     * Deletes (expires) a contact mechanism.
     *
     * @param contactMechId the contact mechanism identifier
     */
    void deleteContactMech(String contactMechId);

    /**
     * Creates a postal address contact mechanism.
     *
     * @param contactMech the contact mechanism data containing postal address fields
     * @return the assigned contactMechId
     */
    String createPostalAddress(ContactMechDTO contactMech);

    /**
     * Updates a postal address contact mechanism.
     *
     * @param contactMech the updated contact mechanism data (contactMechId must be set)
     * @return the new contactMechId
     */
    String updatePostalAddress(ContactMechDTO contactMech);

    /**
     * Creates a telecom number contact mechanism.
     *
     * @param contactMech the contact mechanism data containing telecom fields
     * @return the assigned contactMechId
     */
    String createTelecomNumber(ContactMechDTO contactMech);

    /**
     * Updates a telecom number contact mechanism.
     *
     * @param contactMech the updated contact mechanism data (contactMechId must be set)
     * @return the new contactMechId
     */
    String updateTelecomNumber(ContactMechDTO contactMech);

    /**
     * Creates an email address contact mechanism.
     *
     * @param contactMech the contact mechanism data containing the email address
     * @return the assigned contactMechId
     */
    String createEmailAddress(ContactMechDTO contactMech);

    /**
     * Updates an email address contact mechanism.
     *
     * @param contactMech the updated contact mechanism data (contactMechId must be set)
     * @return the new contactMechId
     */
    String updateEmailAddress(ContactMechDTO contactMech);

    /**
     * Retrieves all contact mechanisms associated with a party.
     *
     * @param partyId the party identifier
     * @return a list of contact mechanisms (may be empty, never {@code null})
     */
    List<ContactMechDTO> getPartyContactMechs(String partyId);
}
