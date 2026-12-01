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

package de.gematik.zeta.client.di

import de.gematik.zeta.logging.Log
import de.gematik.zeta.logging.ZetaLogLevel
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals

class DIContainerTest {
    private val config = mapOf(
        "ZETA_ENV_FILE" to "no-such-file.env",
        "STORAGE_AES_KEY" to "unused",
        "LOG_LEVEL" to "WARN",
    )

    @AfterTest
    fun reset() {
        config.keys.forEach(System::clearProperty)
        Log.clearDestinations()
    }

    @Test
    fun load_appliesLogLevel() {
        Log.clearDestinations()
        config.forEach(System::setProperty)

        assertEquals(ZetaLogLevel.WARN, DIContainer.LOG_LEVEL)
        assertEquals(ZetaLogLevel.ERROR, Log.logLevel)
    }
}
