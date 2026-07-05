package kc.nullblank.ubesdelight.block.behavior.wildcrop

import kc.nullblank.ubesdelight.block.behavior.WildcropBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack

class WildUbe : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.UBE.createItemStack()
        } catch (e: Exception) {
            null
        }
    }
}
