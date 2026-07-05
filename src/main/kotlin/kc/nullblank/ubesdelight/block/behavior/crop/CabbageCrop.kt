package kc.nullblank.ubesdelight.block.behavior.crop

import kc.nullblank.ubesdelight.block.behavior.CropBlock
import kc.nullblank.ubesdelight.registry.Items
import xyz.xenondevs.nova.world.item.NovaItem

object CabbageCrop : CropBlock() {
    override fun resultItem(): NovaItem? {
        return try {
            Items.CABBAGE
        } catch (e : Exception) {
            null
        }
    }
    
    override fun seedItem(): NovaItem? {
        return try {
            Items.CABBAGE_SEEDS
        } catch (e : Exception) {
            null
        }
    }
    
}
