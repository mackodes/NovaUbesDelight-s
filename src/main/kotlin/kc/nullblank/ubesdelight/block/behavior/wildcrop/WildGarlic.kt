package kc.nullblank.ubesdelight.block.behavior.wildcrop

import kc.nullblank.ubesdelight.block.behavior.WildcropBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack

class WildGarlic : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.GARLIC.createItemStack()
        } catch (e: Exception) {
            null
        }
    }
}
