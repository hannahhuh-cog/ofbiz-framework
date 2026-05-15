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
package org.apache.ofbiz.content.api.dto;

import java.io.Serializable;
import java.time.Instant;

/**
 * Data transfer object for the DataResource entity.
 *
 * <p>Fields correspond to {@code applications/datamodel/entitydef/content-entitymodel.xml}
 * entity {@code DataResource}. This DTO is immutable and uses only JDK types.</p>
 */
public class DataResourceDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String dataResourceId;
    private final String dataResourceTypeId;
    private final String dataTemplateTypeId;
    private final String dataCategoryId;
    private final String dataSourceId;
    private final String statusId;
    private final String dataResourceName;
    private final String localeString;
    private final String mimeTypeId;
    private final String characterSetId;
    private final String objectInfo;
    private final String surveyId;
    private final String surveyResponseId;
    private final String relatedDetailId;
    private final String isPublic;
    private final Instant createdDate;
    private final String createdByUserLogin;
    private final Instant lastModifiedDate;
    private final String lastModifiedByUserLogin;

    @SuppressWarnings("ParameterNumber")
    public DataResourceDTO(String dataResourceId, String dataResourceTypeId,
                           String dataTemplateTypeId, String dataCategoryId,
                           String dataSourceId, String statusId,
                           String dataResourceName, String localeString,
                           String mimeTypeId, String characterSetId,
                           String objectInfo, String surveyId,
                           String surveyResponseId, String relatedDetailId,
                           String isPublic, Instant createdDate,
                           String createdByUserLogin, Instant lastModifiedDate,
                           String lastModifiedByUserLogin) {
        this.dataResourceId = dataResourceId;
        this.dataResourceTypeId = dataResourceTypeId;
        this.dataTemplateTypeId = dataTemplateTypeId;
        this.dataCategoryId = dataCategoryId;
        this.dataSourceId = dataSourceId;
        this.statusId = statusId;
        this.dataResourceName = dataResourceName;
        this.localeString = localeString;
        this.mimeTypeId = mimeTypeId;
        this.characterSetId = characterSetId;
        this.objectInfo = objectInfo;
        this.surveyId = surveyId;
        this.surveyResponseId = surveyResponseId;
        this.relatedDetailId = relatedDetailId;
        this.isPublic = isPublic;
        this.createdDate = createdDate;
        this.createdByUserLogin = createdByUserLogin;
        this.lastModifiedDate = lastModifiedDate;
        this.lastModifiedByUserLogin = lastModifiedByUserLogin;
    }

    public String getDataResourceId() {
        return dataResourceId;
    }

    public String getDataResourceTypeId() {
        return dataResourceTypeId;
    }

    public String getDataTemplateTypeId() {
        return dataTemplateTypeId;
    }

    public String getDataCategoryId() {
        return dataCategoryId;
    }

    public String getDataSourceId() {
        return dataSourceId;
    }

    public String getStatusId() {
        return statusId;
    }

    public String getDataResourceName() {
        return dataResourceName;
    }

    public String getLocaleString() {
        return localeString;
    }

    public String getMimeTypeId() {
        return mimeTypeId;
    }

    public String getCharacterSetId() {
        return characterSetId;
    }

    public String getObjectInfo() {
        return objectInfo;
    }

    public String getSurveyId() {
        return surveyId;
    }

    public String getSurveyResponseId() {
        return surveyResponseId;
    }

    public String getRelatedDetailId() {
        return relatedDetailId;
    }

    public String getIsPublic() {
        return isPublic;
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

    @Override
    public String toString() {
        return "DataResourceDTO[dataResourceId=" + dataResourceId
                + ", dataResourceTypeId=" + dataResourceTypeId
                + ", mimeTypeId=" + mimeTypeId + "]";
    }
}
