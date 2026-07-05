package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.registerToolTier
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_PACK)
object ToolTiers {
    
    val FLINT = registerToolTier("flint")
    
}
