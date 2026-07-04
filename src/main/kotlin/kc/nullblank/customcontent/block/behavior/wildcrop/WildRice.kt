package kc.nullblank.farmersdelight.block.behavior.wildcrop

import kc.nullblank.farmersdelight.block.behavior.WildcropBlock
import kc.nullblank.farmersdelight.registry.Items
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