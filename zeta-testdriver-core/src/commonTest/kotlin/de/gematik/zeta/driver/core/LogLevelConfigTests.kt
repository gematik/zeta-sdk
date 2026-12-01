/*
 * #%L
 * ZETA-Client
 * %%
 * (C) EY Strategy & Transactions GmbH, 2025, licensed for gematik GmbH
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * ******
 *
 * For additional notes and disclaimer from gematik and in case of changes by gematik find details in the "Readme" file.
 * #L%
 */

package de.gematik.zeta.driver.core

import de.gematik.zeta.logging.ZetaLogLevel
import kotlin.test.Test
import kotlin.test.assertEquals

class LogLevelConfigTests {
    @Test
    fun parseLogLevel_notSet_usesDriverDefault() {
        assertEquals(ZetaLogLevel.DEBUG, parseLogLevel(null, ZetaLogLevel.DEBUG))
        assertEquals(ZetaLogLevel.WARN, parseLogLevel("  ", ZetaLogLevel.WARN))
    }

    @Test
    fun parseLogLevel_set_overridesDriverDefault() {
        assertEquals(ZetaLogLevel.ERROR, parseLogLevel("ERROR", ZetaLogLevel.DEBUG))
        assertEquals(ZetaLogLevel.INFO, parseLogLevel(" info ", ZetaLogLevel.WARN))
    }

    @Test
    fun parseLogLevel_unknown_usesDriverDefault() {
        assertEquals(ZetaLogLevel.WARN, parseLogLevel("VERBOSE", ZetaLogLevel.WARN))
    }
}
