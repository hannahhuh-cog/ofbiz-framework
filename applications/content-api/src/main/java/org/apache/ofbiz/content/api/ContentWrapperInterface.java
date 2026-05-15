/*******************************************************************************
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
 *******************************************************************************/
package org.apache.ofbiz.content.api;

import org.apache.ofbiz.base.util.StringUtil;

/**
 * Content Wrapper API Interface.
 * Defines the contract for content wrapper implementations across modules.
 * Modules should depend on this interface rather than the concrete content module.
 */
public interface ContentWrapperInterface {

    String CACHE_KEY_SEPARATOR = "::";

    /**
     * Get content by content type ID and encoder type.
     * @param contentTypeId the content type identifier
     * @param encoderType the encoder type for sanitization
     * @return the wrapped content string
     */
    StringUtil.StringWrapper get(String contentTypeId, String encoderType);
}
