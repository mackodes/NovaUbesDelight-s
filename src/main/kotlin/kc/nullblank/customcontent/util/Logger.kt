@file:Suppress("unused")

package kc.nullblank.customcontent.util

import kc.nullblank.customcontent.KCCustomNovaAddon

object Logger {
        fun error(message: String) {
                KCCustomNovaAddon.logger.error(message)
        }
        fun warn(message: String) {
                KCCustomNovaAddon.logger.warn(message)
        }
        fun debug(message: String) {
                KCCustomNovaAddon.logger.debug(message)
        }
        fun info(message: String) {
                KCCustomNovaAddon.logger.info(message)
        }
        fun trace(message: String) {
                KCCustomNovaAddon.logger.trace(message)
        }
}