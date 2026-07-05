package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.registerWailaToolIconProvider
import kc.nullblank.ubesdelight.WailaToolIconProvider
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Suppress("unused")
@Init(stage = InitStage.PRE_WORLD)
object WailaToolIconProviders {
    val ACTIProvider = registerWailaToolIconProvider("ubesdelight", WailaToolIconProvider)
}
