package kc.nullblank.farmersdelight.block.behavior.wildcrop

import kc.nullblank.farmersdelight.block.behavior.WildcropBlock
import kc.nullblank.farmersdelight.registry.Items
import org.bukkit.inventory.ItemStack

class WildOnions : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.ONION.createItemStack()
        } catch (e : Exception) {
            null
        }
    }
}