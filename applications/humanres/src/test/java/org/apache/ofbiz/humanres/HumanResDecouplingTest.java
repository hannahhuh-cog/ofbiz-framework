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
package org.apache.ofbiz.humanres;

import java.lang.reflect.Method;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Tests to verify the humanres module has no direct Java class dependencies
 * on the party module after decoupling.
 */
public class HumanResDecouplingTest {

    @Test
    public void testHumanResEventsHasNoDirectPartyImports() throws ClassNotFoundException {
        Class<?> hrEventsClass = Class.forName("org.apache.ofbiz.humanres.HumanResEvents");
        for (Method method : hrEventsClass.getDeclaredMethods()) {
            for (Class<?> paramType : method.getParameterTypes()) {
                assertFalse("HumanResEvents should not directly reference party classes: " + paramType.getName(),
                        paramType.getName().startsWith("org.apache.ofbiz.party."));
            }
            if (method.getReturnType() != null) {
                assertFalse("HumanResEvents should not directly return party classes: " + method.getReturnType().getName(),
                        method.getReturnType().getName().startsWith("org.apache.ofbiz.party."));
            }
        }
    }

    @Test
    public void testGetChildHRCategoryTreeMethodExists() throws ClassNotFoundException, NoSuchMethodException {
        Class<?> hrEventsClass = Class.forName("org.apache.ofbiz.humanres.HumanResEvents");
        Method method = hrEventsClass.getMethod("getChildHRCategoryTree",
                jakarta.servlet.http.HttpServletRequest.class,
                jakarta.servlet.http.HttpServletResponse.class);
        assertTrue("getChildHRCategoryTree method should exist", method != null);
    }
}
