package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.registerToolTier
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_PACK)
object ToolTiers {
    
    val FLINT = registerToolTier("flint")
    
}
