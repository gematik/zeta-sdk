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

package de.gematik.zeta.sdk.authentication

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ZetaErrorTest {
    @Test
    fun zetaError_decodeOrNull_ignoresUnknownFields() =
        assertEquals(
            ZetaError("invalid_otp", "wrong code", "https://example.com/e"),
            ZetaError.decodeOrNull(
                """{"error":"invalid_otp","error_description":"wrong code","error_uri":"https://example.com/e","denial_reason":"policy_denied","future":1}""",
            ),
        )

    @Test
    fun zetaError_decodeOrNull_returnsNullForProblemJson() =
        assertNull(ZetaError.decodeOrNull("""{"status":400,"code":"invalidCode"}"""))

    @Test
    fun zetaError_decodeOrNull_returnsNullForNonJson() = assertNull(ZetaError.decodeOrNull("Bad Request"))

    @Test
    fun zetaError_decodeOrNull_returnsNullWhenErrorMissing() =
        assertNull(ZetaError.decodeOrNull("""{"error_description":"something went wrong"}"""))

    @Test
    fun zetaError_roundTripsDescription() {
        val original = ZetaError("invalid_request", "missing code_verifier")

        val encoded = Json.encodeToString(ZetaError.serializer(), original)

        assertEquals(setOf("error", "error_description"), Json.parseToJsonElement(encoded).jsonObject.keys)
        assertEquals(original, ZetaError.decodeOrNull(encoded))
    }

    @Test
    fun zetaError_omitsUnsetFields() {
        val encoded = Json.encodeToString(ZetaError.serializer(), ZetaError("invalid_client"))

        assertEquals(setOf("error"), Json.parseToJsonElement(encoded).jsonObject.keys)
    }
}
