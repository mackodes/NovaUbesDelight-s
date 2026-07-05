@file:Suppress("unused")

package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.feature
import kc.nullblank.ubesdelight.world.feature.WildCropFeature
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.world.generation.ExperimentalWorldGen

@OptIn(ExperimentalWorldGen::class)
@Init(stage = InitStage.POST_PACK_PRE_WORLD)
object FeatureTypes {
    
    val WILD_CROP_FEATURE = feature("wild_crop", WildCropFeature)
    
}