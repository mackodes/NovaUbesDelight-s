@file:Suppress("unused")

package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.feature
import kc.nullblank.customcontent.world.feature.WildCropFeature
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.world.generation.ExperimentalWorldGen

@OptIn(ExperimentalWorldGen::class)
@Init(stage = InitStage.POST_PACK_PRE_WORLD)
object FeatureTypes {
    
    val WILD_CROP_FEATURE = feature("wild_crop", WildCropFeature)
    
}