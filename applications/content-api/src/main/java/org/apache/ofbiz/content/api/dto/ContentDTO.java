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
 * Data transfer object for the Content entity.
 *
 * <p>Fields correspond to {@code applications/datamodel/entitydef/content-entitymodel.xml}
 * entity {@code Content}. This DTO is immutable and uses only JDK types.</p>
 */
public class ContentDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String contentId;
    private final String contentTypeId;
    private final String ownerContentId;
    private final String decoratorContentId;
    private final String instanceOfContentId;
    private final String dataResourceId;
    private final String templateDataResourceId;
    private final String dataSourceId;
    private final String statusId;
    private final String privilegeEnumId;
    private final String serviceName;
    private final String customMethodId;
    private final String contentName;
    private final String description;
    private final String localeString;
    private final String mimeTypeId;
    private final String characterSetId;
    private final Long childLeafCount;
    private final Long childBranchCount;
    private final Instant createdDate;
    private final String createdByUserLogin;
    private final Instant lastModifiedDate;
    private final String lastModifiedByUserLogin;

    @SuppressWarnings("ParameterNumber")
    public ContentDTO(String contentId, String contentTypeId,
                      String ownerContentId, String decoratorContentId,
                      String instanceOfContentId, String dataResourceId,
                      String templateDataResourceId, String dataSourceId,
                      String statusId, String privilegeEnumId,
                      String serviceName, String customMethodId,
                      String contentName, String description,
                      String localeString, String mimeTypeId,
                      String characterSetId, Long childLeafCount,
                      Long childBranchCount, Instant createdDate,
                      String createdByUserLogin, Instant lastModifiedDate,
                      String lastModifiedByUserLogin) {
        this.contentId = contentId;
        this.contentTypeId = contentTypeId;
        this.ownerContentId = ownerContentId;
        this.decoratorContentId = decoratorContentId;
        this.instanceOfContentId = instanceOfContentId;
        this.dataResourceId = dataResourceId;
        this.templateDataResourceId = templateDataResourceId;
        this.dataSourceId = dataSourceId;
        this.statusId = statusId;
        this.privilegeEnumId = privilegeEnumId;
        this.serviceName = serviceName;
        this.customMethodId = customMethodId;
        this.contentName = contentName;
        this.description = description;
        this.localeString = localeString;
        this.mimeTypeId = mimeTypeId;
        this.characterSetId = characterSetId;
        this.childLeafCount = childLeafCount;
        this.childBranchCount = childBranchCount;
        this.createdDate = createdDate;
        this.createdByUserLogin = createdByUserLogin;
        this.lastModifiedDate = lastModifiedDate;
        this.lastModifiedByUserLogin = lastModifiedByUserLogin;
    }

    public String getContentId() {
        return contentId;
    }

    public String getContentTypeId() {
        return contentTypeId;
    }

    public String getOwnerContentId() {
        return ownerContentId;
    }

    public String getDecoratorContentId() {
        return decoratorContentId;
    }

    public String getInstanceOfContentId() {
        return instanceOfContentId;
    }

    public String getDataResourceId() {
        return dataResourceId;
    }

    public String getTemplateDataResourceId() {
        return templateDataResourceId;
    }

    public String getDataSourceId() {
        return dataSourceId;
    }

    public String getStatusId() {
        return statusId;
    }

    public String getPrivilegeEnumId() {
        return privilegeEnumId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getCustomMethodId() {
        return customMethodId;
    }

    public String getContentName() {
        return contentName;
    }

    public String getDescription() {
        return description;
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

    public Long getChildLeafCount() {
        return childLeafCount;
    }

    public Long getChildBranchCount() {
        return childBranchCount;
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
        return "ContentDTO[contentId=" + contentId + ", contentTypeId="
                + contentTypeId + ", contentName=" + contentName + "]";
    }
}
