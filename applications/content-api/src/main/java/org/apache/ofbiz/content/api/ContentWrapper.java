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

/**
 * Base interface for content wrappers.
 *
 * <p>Content wrappers provide a uniform way to retrieve localized,
 * encoded content fields from domain entities (e.g. Product, Order,
 * WorkEffort, Party). Module-specific wrappers extend this interface
 * to add entity-specific content retrieval.</p>
 *
 * <p>Modeled after the existing {@code org.apache.ofbiz.content.content.ContentWrapper}
 * interface in the content module. Implementations in product, order,
 * workeffort, and party modules implement this contract.</p>
 */
public interface ContentWrapper {

    /**
     * Retrieves the content value for the given content type,
     * applying the specified encoding.
     *
     * @param contentTypeId the content type identifier (e.g. "PRODUCT_NAME",
     *        "DESCRIPTION", "LONG_DESCRIPTION")
     * @param encoderType the encoder to apply (e.g. "html", "raw",
     *        {@code null} for no encoding)
     * @return the encoded content value, or {@code null} if not found
     */
    String get(String contentTypeId, String encoderType);
}
