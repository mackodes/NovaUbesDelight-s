package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.registerToolCategory
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_PACK)
object ToolCategories {
    val KNIFE = registerToolCategory("knife")
}