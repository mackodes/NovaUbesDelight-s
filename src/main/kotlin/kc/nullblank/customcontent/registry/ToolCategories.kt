package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.registerToolCategory
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_PACK)
object ToolCategories {
    val KNIFE = registerToolCategory("knife")
}