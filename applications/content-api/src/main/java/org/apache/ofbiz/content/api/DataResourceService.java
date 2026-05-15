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
package org.apache.ofbiz.content.api;

import java.util.Locale;

import org.apache.ofbiz.content.api.dto.DataResourceDTO;
import org.apache.ofbiz.content.api.dto.ElectronicTextDTO;

/**
 * Service interface for data resource creation, retrieval, and rendering.
 *
 * <p>Extracted from {@code org.apache.ofbiz.content.data.DataResourceWorker}.
 * Implementations bridge the OFBiz service-engine layer to this
 * technology-neutral contract.</p>
 */
public interface DataResourceService {

    /**
     * Creates a new data resource.
     *
     * @param dataResource the data resource data
     * @return the assigned dataResourceId
     */
    String createDataResource(DataResourceDTO dataResource);

    /**
     * Updates an existing data resource.
     *
     * @param dataResource the updated data resource data (dataResourceId must be set)
     */
    void updateDataResource(DataResourceDTO dataResource);

    /**
     * Retrieves a data resource by its identifier.
     *
     * @param dataResourceId the data resource identifier
     * @return the data resource data, or {@code null} if not found
     */
    DataResourceDTO getDataResource(String dataResourceId);

    /**
     * Retrieves the electronic text associated with a data resource.
     *
     * @param dataResourceId the data resource identifier
     * @return the electronic text data, or {@code null} if not found
     */
    ElectronicTextDTO getElectronicText(String dataResourceId);

    /**
     * Creates or updates the electronic text for a data resource.
     *
     * @param electronicText the electronic text data (dataResourceId must be set)
     */
    void saveElectronicText(ElectronicTextDTO electronicText);

    /**
     * Renders a data resource as text.
     *
     * @param dataResourceId the data resource identifier
     * @param locale the rendering locale
     * @param mimeTypeId the desired MIME type (may be {@code null})
     * @param cache whether to use the entity cache
     * @return the rendered text
     */
    String renderDataResourceAsText(String dataResourceId, Locale locale,
            String mimeTypeId, boolean cache);

    /**
     * Determines the MIME type for a data resource.
     *
     * @param dataResourceId the data resource identifier
     * @return the MIME type identifier, or {@code null} if not determinable
     */
    String getMimeType(String dataResourceId);

    /**
     * Retrieves the binary content of a data resource as a byte array.
     *
     * @param dataResourceId the data resource identifier
     * @return the binary data, or {@code null} if not found
     */
    byte[] getDataResourceContent(String dataResourceId);

    /**
     * Checks data resource permissions for the given operation context.
     *
     * @param dataResourceId the data resource identifier
     * @param targetOperation the operation to check
     * @param partyId the party requesting access
     * @return {@code true} if access is granted
     */
    boolean checkDataResourcePermission(String dataResourceId,
            String targetOperation, String partyId);

    /**
     * Returns the configured upload path for data resource content.
     *
     * @return the upload path
     */
    String getDataResourceContentUploadPath();
}
