package kc.nullblank.farmersdelight.registry

import kc.nullblank.farmersdelight.NovaFarmersDelight.registerWailaToolIconProvider
import kc.nullblank.farmersdelight.WailaToolIconProvider
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_WORLD)
object WailaToolIconProviders {
    val ACTIProvider = registerWailaToolIconProvider("farmersdelight", WailaToolIconProvider)
}
