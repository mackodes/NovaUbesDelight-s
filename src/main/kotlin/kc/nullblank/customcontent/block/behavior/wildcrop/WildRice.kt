package kc.nullblank.customcontent.block.behavior.wildcrop

import kc.nullblank.customcontent.block.behavior.WildcropBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack

class WildRice : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.RICE.createItemStack()
        } catch (e : Exception) {
            null
        }
    }
}