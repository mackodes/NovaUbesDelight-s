@file:Suppress("unused")

package kc.nullblank.farmersdelight.registry

import kc.nullblank.farmersdelight.NovaFarmersDelight.feature
import kc.nullblank.farmersdelight.world.feature.WildCropFeature
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.world.generation.ExperimentalWorldGen

@OptIn(ExperimentalWorldGen::class)
@Init(stage = InitStage.POST_PACK_PRE_WORLD)
object FeatureTypes {
    
    val WILD_CROP_FEATURE = feature("wild_crop", WildCropFeature)
    
}