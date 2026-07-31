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

import java.time.Instant;
import java.time.LocalDate;

/**
 * Data transfer object for the Person entity.
 *
 * <p>Extends {@link PartyDTO} with person-specific fields from
 * {@code applications/datamodel/entitydef/party-entitymodel.xml}
 * entity {@code Person}.</p>
 */
public class PersonDTO extends PartyDTO {

    private static final long serialVersionUID = 1L;

    private final String salutation;
    private final String firstName;
    private final String middleName;
    private final String lastName;
    private final String personalTitle;
    private final String suffix;
    private final String nickname;
    private final String firstNameLocal;
    private final String middleNameLocal;
    private final String lastNameLocal;
    private final String otherLocal;
    private final String memberId;
    private final String gender;
    private final LocalDate birthDate;
    private final LocalDate deceasedDate;
    private final String comments;
    private final String cardId;

    @SuppressWarnings("ParameterNumber")
    public PersonDTO(String partyId, String partyTypeId, String externalId,
                     String preferredCurrencyUomId, String description, String statusId,
                     Instant createdDate, String createdByUserLogin,
                     Instant lastModifiedDate, String lastModifiedByUserLogin,
                     String dataSourceId, String isUnread,
                     String salutation, String firstName, String middleName,
                     String lastName, String personalTitle, String suffix,
                     String nickname, String firstNameLocal, String middleNameLocal,
                     String lastNameLocal, String otherLocal, String memberId,
                     String gender, LocalDate birthDate, LocalDate deceasedDate,
                     String comments, String cardId) {
        super(partyId, partyTypeId, externalId, preferredCurrencyUomId, description,
                statusId, createdDate, createdByUserLogin, lastModifiedDate,
                lastModifiedByUserLogin, dataSourceId, isUnread);
        this.salutation = salutation;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.personalTitle = personalTitle;
        this.suffix = suffix;
        this.nickname = nickname;
        this.firstNameLocal = firstNameLocal;
        this.middleNameLocal = middleNameLocal;
        this.lastNameLocal = lastNameLocal;
        this.otherLocal = otherLocal;
        this.memberId = memberId;
        this.gender = gender;
        this.birthDate = birthDate;
        this.deceasedDate = deceasedDate;
        this.comments = comments;
        this.cardId = cardId;
    }

    public String getSalutation() {
        return salutation;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPersonalTitle() {
        return personalTitle;
    }

    public String getSuffix() {
        return suffix;
    }

    public String getNickname() {
        return nickname;
    }

    public String getFirstNameLocal() {
        return firstNameLocal;
    }

    public String getMiddleNameLocal() {
        return middleNameLocal;
    }

    public String getLastNameLocal() {
        return lastNameLocal;
    }

    public String getOtherLocal() {
        return otherLocal;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public LocalDate getDeceasedDate() {
        return deceasedDate;
    }

    public String getComments() {
        return comments;
    }

    public String getCardId() {
        return cardId;
    }

    @Override
    public String toString() {
        return "PersonDTO[partyId=" + getPartyId() + ", firstName=" + firstName
                + ", lastName=" + lastName + "]";
    }
}
