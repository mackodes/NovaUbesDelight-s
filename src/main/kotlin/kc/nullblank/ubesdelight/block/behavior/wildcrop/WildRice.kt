package kc.nullblank.ubesdelight.block.behavior.wildcrop

import kc.nullblank.ubesdelight.block.behavior.WildcropBlock
import kc.nullblank.ubesdelight.registry.Items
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