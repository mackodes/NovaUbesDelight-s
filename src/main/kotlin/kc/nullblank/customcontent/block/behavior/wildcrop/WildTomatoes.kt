package kc.nullblank.farmersdelight.block.behavior.wildcrop

import kc.nullblank.farmersdelight.block.behavior.WildcropBlock
import kc.nullblank.farmersdelight.registry.Items
import org.bukkit.inventory.ItemStack

class WildTomatoes : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.TOMATO_SEEDS.createItemStack()
        } catch (e : Exception) {
            null
        }
    }
}