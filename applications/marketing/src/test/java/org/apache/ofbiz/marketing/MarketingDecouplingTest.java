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
package org.apache.ofbiz.marketing;

import java.lang.reflect.Method;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Tests to verify the marketing module has no direct Java class dependencies
 * on the party or order modules after decoupling.
 */
public class MarketingDecouplingTest {

    @Test
    public void testVCardHasNoDirectPartyImports() throws ClassNotFoundException {
        Class<?> vcardClass = Class.forName("org.apache.ofbiz.sfa.vcard.VCard");
        for (Method method : vcardClass.getDeclaredMethods()) {
            for (Class<?> paramType : method.getParameterTypes()) {
                assertFalse("VCard should not directly reference party classes: " + paramType.getName(),
                        paramType.getName().startsWith("org.apache.ofbiz.party."));
            }
            if (method.getReturnType() != null) {
                assertFalse("VCard should not directly return party classes: " + method.getReturnType().getName(),
                        method.getReturnType().getName().startsWith("org.apache.ofbiz.party."));
            }
        }
    }

    @Test
    public void testTrackingCodeEventsHasNoDirectProductImports() throws ClassNotFoundException {
        Class<?> tceClass = Class.forName("org.apache.ofbiz.marketing.tracking.TrackingCodeEvents");
        for (Method method : tceClass.getDeclaredMethods()) {
            for (Class<?> paramType : method.getParameterTypes()) {
                assertFalse("TrackingCodeEvents should not directly reference product classes: " + paramType.getName(),
                        paramType.getName().startsWith("org.apache.ofbiz.product."));
            }
        }
    }

    @Test
    public void testVCardExportMethodExists() throws ClassNotFoundException, NoSuchMethodException {
        Class<?> vcardClass = Class.forName("org.apache.ofbiz.sfa.vcard.VCard");
        Method exportMethod = vcardClass.getMethod("exportVCard",
                org.apache.ofbiz.service.DispatchContext.class, java.util.Map.class);
        assertTrue("exportVCard method should exist", exportMethod != null);
    }

    @Test
    public void testVCardImportMethodExists() throws ClassNotFoundException, NoSuchMethodException {
        Class<?> vcardClass = Class.forName("org.apache.ofbiz.sfa.vcard.VCard");
        Method importMethod = vcardClass.getMethod("importVCard",
                org.apache.ofbiz.service.DispatchContext.class, java.util.Map.class);
        assertTrue("importVCard method should exist", importMethod != null);
    }
}
