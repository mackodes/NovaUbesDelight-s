package kc.nullblank.customcontent.block.behavior.crop

import kc.nullblank.customcontent.block.behavior.CropBlock
import kc.nullblank.customcontent.registry.Items
import xyz.xenondevs.nova.world.item.NovaItem

object OnionCrop : CropBlock() {
    override fun resultItem(): NovaItem? {
        return try {
            Items.ONION
        } catch (e : Exception) {
            null
        }
    }
    
    override fun seedItem(): NovaItem? {
        return try {
            Items.ONION
        } catch (e : Exception) {
            null
        }
    }
    
}
