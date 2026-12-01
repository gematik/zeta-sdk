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

package de.gematik.zeta.client.config

import de.gematik.zeta.logging.Log
import de.gematik.zeta.logging.ZetaLogLevel
import de.gematik.zeta.logging.ZetaLogger
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals

class LogLevelConfigTest {
    @AfterTest
    fun resetLog() = Log.clearDestinations()

    @Test
    fun parseLogLevel_null_isInfo() = assertEquals(ZetaLogLevel.INFO, parseLogLevel(null))

    @Test
    fun parseLogLevel_blank_isInfo() = assertEquals(ZetaLogLevel.INFO, parseLogLevel("  "))

    @Test
    fun parseLogLevel_isCaseInsensitiveAndTrimmed() {
        assertEquals(ZetaLogLevel.DEBUG, parseLogLevel(" debug "))
        assertEquals(ZetaLogLevel.WARN, parseLogLevel("Warn"))
    }

    @Test
    fun parseLogLevel_eachValue() {
        assertEquals(ZetaLogLevel.DEBUG, parseLogLevel("DEBUG"))
        assertEquals(ZetaLogLevel.INFO, parseLogLevel("INFO"))
        assertEquals(ZetaLogLevel.WARN, parseLogLevel("WARN"))
        assertEquals(ZetaLogLevel.ERROR, parseLogLevel("ERROR"))
        assertEquals(ZetaLogLevel.NONE, parseLogLevel("NONE"))
    }

    @Test
    fun parseLogLevel_unknown_isInfo() {
        assertEquals(ZetaLogLevel.INFO, parseLogLevel("VERBOSE"))
        assertEquals(ZetaLogLevel.INFO, parseLogLevel("5"))
    }

    @Test
    fun parseLogLevel_unknown_isReportedAtDefaultLevel() {
        Log.clearDestinations()
        val messages = mutableListOf<String>()
        Log.setLogger(object : ZetaLogger {
            override fun d(tag: String?, message: () -> String, throwable: Throwable?) { messages += message() }
            override fun i(tag: String?, message: () -> String, throwable: Throwable?) { messages += message() }
            override fun w(tag: String?, message: () -> String, throwable: Throwable?) { messages += message() }
            override fun e(tag: String?, message: () -> String, throwable: Throwable?) { messages += message() }
        })

        parseLogLevel("VERBOSE")

        assertEquals(listOf("Unknown LOG_LEVEL 'VERBOSE', using INFO"), messages)
    }
}
