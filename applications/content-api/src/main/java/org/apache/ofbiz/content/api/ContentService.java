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

import java.util.List;
import java.util.Locale;

import org.apache.ofbiz.content.api.dto.ContentDTO;

/**
 * Service interface for Content CRUD, retrieval, and permission checking.
 *
 * <p>Extracted from {@code org.apache.ofbiz.content.content.ContentWorker}.
 * Implementations bridge the OFBiz service-engine layer to this
 * technology-neutral contract.</p>
 */
public interface ContentService {

    /**
     * Creates a new content record.
     *
     * @param content the content data
     * @return the assigned contentId
     */
    String createContent(ContentDTO content);

    /**
     * Updates an existing content record.
     *
     * @param content the updated content data (contentId must be set)
     */
    void updateContent(ContentDTO content);

    /**
     * Retrieves a content record by its identifier.
     *
     * @param contentId the content identifier
     * @return the content data, or {@code null} if not found
     */
    ContentDTO getContent(String contentId);

    /**
     * Finds a content record suitable for rendering, resolving publish
     * points, locale alternates, and party-specific content.
     *
     * @param contentId the content identifier
     * @param locale the desired locale (may be {@code null})
     * @param partyId the party identifier for role-based content (may be {@code null})
     * @param roleTypeId the role type for party-specific content (may be {@code null})
     * @param cache whether to use the entity cache
     * @return the resolved content data, or {@code null} if not found
     */
    ContentDTO findContentForRendering(String contentId, Locale locale,
            String partyId, String roleTypeId, boolean cache);

    /**
     * Renders a content record as text.
     *
     * @param contentId the content identifier
     * @param locale the rendering locale
     * @param mimeTypeId the desired MIME type (may be {@code null})
     * @param cache whether to use the entity cache
     * @return the rendered text
     */
    String renderContentAsText(String contentId, Locale locale,
            String mimeTypeId, boolean cache);

    /**
     * Renders sub-content identified by a map key as text.
     *
     * @param contentId the parent content identifier
     * @param mapKey the sub-content map key
     * @param locale the rendering locale
     * @param mimeTypeId the desired MIME type (may be {@code null})
     * @param cache whether to use the entity cache
     * @return the rendered text
     */
    String renderSubContentAsText(String contentId, String mapKey,
            Locale locale, String mimeTypeId, boolean cache);

    /**
     * Checks content permissions for the given operation context.
     *
     * @param contentId the content identifier
     * @param targetOperation the operation to check (e.g. "CONTENT_CREATE")
     * @param partyId the party requesting access
     * @return {@code true} if access is granted
     */
    boolean checkContentPermission(String contentId,
            String targetOperation, String partyId);

    /**
     * Retrieves the content type ancestry chain for a given content type.
     *
     * @param contentTypeId the content type identifier
     * @return the list of ancestor content type identifiers
     */
    List<String> getContentTypeAncestry(String contentTypeId);

    /**
     * Retrieves sub-content for a given parent content and map key.
     *
     * @param contentId the parent content identifier
     * @param mapKey the sub-content map key
     * @return the sub-content data, or {@code null} if not found
     */
    ContentDTO getSubContent(String contentId, String mapKey);

    /**
     * Retrieves associated content records.
     *
     * @param contentId the content identifier
     * @param linkDir the association direction ("From" or "To")
     * @param assocTypes the association types to include (may be {@code null} for all)
     * @return a list of associated content records (may be empty, never {@code null})
     */
    List<ContentDTO> getAssociatedContent(String contentId, String linkDir,
            List<String> assocTypes);
}
