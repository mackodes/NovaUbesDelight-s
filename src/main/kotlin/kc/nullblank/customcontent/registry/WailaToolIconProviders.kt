package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.registerWailaToolIconProvider
import kc.nullblank.customcontent.WailaToolIconProvider
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_WORLD)
object WailaToolIconProviders {
    val ACTIProvider = registerWailaToolIconProvider("nullb-farmersdelight", WailaToolIconProvider)
}
