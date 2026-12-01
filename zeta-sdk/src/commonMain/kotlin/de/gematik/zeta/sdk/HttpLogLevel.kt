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

internal fun ZetaLogLevel.toHttpLogLevel(): LogLevel = when (this) {
    ZetaLogLevel.DEBUG -> LogLevel.ALL
    ZetaLogLevel.INFO -> LogLevel.INFO
    ZetaLogLevel.WARN, ZetaLogLevel.ERROR, ZetaLogLevel.NONE -> LogLevel.NONE
}

/**
 * HTTP log level the SDK applies to its clients, or `null` to keep the
 * `logging()` of the integrator's own `httpClientBuilder`.
 */
internal fun httpLogLevelFor(
    configLevel: ZetaLogLevel?,
    hasCustomBuilder: Boolean,
    globalLevel: ZetaLogLevel,
): LogLevel? = when {
    configLevel != null -> configLevel.toHttpLogLevel()
    !hasCustomBuilder -> globalLevel.toHttpLogLevel()
    else -> null
}
