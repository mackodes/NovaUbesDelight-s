@file:Suppress("unused")

package kc.nullblank.ubesdelight.util

import kc.nullblank.ubesdelight.UbesDelight

object Logger {
        fun error(message: String) {
                UbesDelight.logger.error(message)
        }
        fun warn(message: String) {
                UbesDelight.logger.warn(message)
        }
        fun debug(message: String) {
                UbesDelight.logger.debug(message)
        }
        fun info(message: String) {
                UbesDelight.logger.info(message)
        }
        fun trace(message: String) {
                UbesDelight.logger.trace(message)
        }
}