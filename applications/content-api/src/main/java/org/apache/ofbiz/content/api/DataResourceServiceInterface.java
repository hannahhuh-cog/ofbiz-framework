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

/**
 * Data Resource Service API constants.
 * Defines the service names for data resource operations.
 * Other modules should use the service dispatcher to invoke these operations
 * rather than depending on the content implementation module directly.
 */
public final class DataResourceServiceInterface {

    /** Service name for retrieving content and its associated data resource. */
    public static final String GET_CONTENT_AND_DATA_RESOURCE = "getContentAndDataResource";

    /** Service name for retrieving a data resource. */
    public static final String GET_DATA_RESOURCE = "getDataResource";

    /** Service name for creating a data resource. */
    public static final String CREATE_DATA_RESOURCE = "createDataResource";

    /** Service name for updating a data resource. */
    public static final String UPDATE_DATA_RESOURCE = "updateDataResource";

    /** Service name for creating content. */
    public static final String CREATE_CONTENT = "createContent";

    /** Service name for updating content. */
    public static final String UPDATE_CONTENT = "updateContent";

    private DataResourceServiceInterface() { }
}
