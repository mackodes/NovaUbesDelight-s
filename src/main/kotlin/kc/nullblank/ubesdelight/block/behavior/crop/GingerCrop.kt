package kc.nullblank.ubesdelight.block.behavior.crop

import kc.nullblank.ubesdelight.block.behavior.CropBlock
import kc.nullblank.ubesdelight.registry.Items
import xyz.xenondevs.nova.world.item.NovaItem

object GingerCrop : CropBlock() {
    override fun resultItem(): NovaItem? = try {
        Items.GINGER
    } catch (e: Exception) {
        null
    }
    
    override fun seedItem(): NovaItem? = try {
        Items.GINGER
    } catch (e: Exception) {
        null
    }
}
