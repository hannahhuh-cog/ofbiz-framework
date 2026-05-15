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

/**
 * Data transfer object for the ElectronicText entity.
 *
 * <p>Fields correspond to {@code applications/datamodel/entitydef/content-entitymodel.xml}
 * entity {@code ElectronicText}. This DTO is immutable and uses only JDK types.</p>
 */
public class ElectronicTextDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String dataResourceId;
    private final String textData;

    public ElectronicTextDTO(String dataResourceId, String textData) {
        this.dataResourceId = dataResourceId;
        this.textData = textData;
    }

    public String getDataResourceId() {
        return dataResourceId;
    }

    public String getTextData() {
        return textData;
    }

    @Override
    public String toString() {
        return "ElectronicTextDTO[dataResourceId=" + dataResourceId + "]";
    }
}
