package kc.nullblank.farmersdelight.registry

import kc.nullblank.farmersdelight.NovaFarmersDelight.registerToolTier
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_PACK)
object ToolTiers {
    
    val FLINT = registerToolTier("flint")
    
}
