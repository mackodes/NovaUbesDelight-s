package kc.nullblank.ubesdelight.block.behavior.crop

import kc.nullblank.ubesdelight.block.behavior.CropBlock
import kc.nullblank.ubesdelight.registry.Items
import xyz.xenondevs.nova.world.item.NovaItem

object UbeCrop : CropBlock() {
    override fun resultItem(): NovaItem? = try {
        Items.UBE
    } catch (e: Exception) {
        null
    }
    
    override fun seedItem(): NovaItem? = try {
        Items.UBE
    } catch (e: Exception) {
        null
    }
}
