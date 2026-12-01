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

package de.gematik.zeta.sdk

import de.gematik.zeta.logging.ZetaLogLevel
import io.ktor.client.plugins.logging.LogLevel
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@Suppress("FunctionNaming")
class HttpLogLevelTest {

    @Test
    fun toHttpLogLevel_debug_mapsToAll() = assertEquals(LogLevel.ALL, ZetaLogLevel.DEBUG.toHttpLogLevel())

    @Test
    fun toHttpLogLevel_info_mapsToInfo() = assertEquals(LogLevel.INFO, ZetaLogLevel.INFO.toHttpLogLevel())

    @Test
    fun toHttpLogLevel_warn_mapsToNone() = assertEquals(LogLevel.NONE, ZetaLogLevel.WARN.toHttpLogLevel())

    @Test
    fun toHttpLogLevel_error_mapsToNone() = assertEquals(LogLevel.NONE, ZetaLogLevel.ERROR.toHttpLogLevel())

    @Test
    fun toHttpLogLevel_none_mapsToNone() = assertEquals(LogLevel.NONE, ZetaLogLevel.NONE.toHttpLogLevel())

    @Test
    fun httpLogLevelFor_explicitLevel_winsOverCustomBuilder() =
        assertEquals(LogLevel.NONE, httpLogLevelFor(ZetaLogLevel.ERROR, hasCustomBuilder = true, globalLevel = ZetaLogLevel.DEBUG))

    @Test
    fun httpLogLevelFor_explicitLevel_withoutCustomBuilder() =
        assertEquals(LogLevel.ALL, httpLogLevelFor(ZetaLogLevel.DEBUG, hasCustomBuilder = false, globalLevel = ZetaLogLevel.ERROR))

    @Test
    fun httpLogLevelFor_noLevel_customBuilder_keepsBuilderLogging() =
        assertNull(httpLogLevelFor(null, hasCustomBuilder = true, globalLevel = ZetaLogLevel.DEBUG))

    @Test
    fun httpLogLevelFor_noLevel_noCustomBuilder_followsGlobalLevel() {
        assertEquals(LogLevel.ALL, httpLogLevelFor(null, hasCustomBuilder = false, globalLevel = ZetaLogLevel.DEBUG))
        assertEquals(LogLevel.INFO, httpLogLevelFor(null, hasCustomBuilder = false, globalLevel = ZetaLogLevel.INFO))
        assertEquals(LogLevel.NONE, httpLogLevelFor(null, hasCustomBuilder = false, globalLevel = ZetaLogLevel.ERROR))
    }
}
