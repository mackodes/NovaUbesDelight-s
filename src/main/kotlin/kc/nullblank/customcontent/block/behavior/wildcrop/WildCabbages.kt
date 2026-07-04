package kc.nullblank.customcontent.block.behavior.wildcrop

import kc.nullblank.customcontent.block.behavior.WildcropBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack

class WildCabbages : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Items.CABBAGE_SEEDS.createItemStack()
        } catch (e : Exception) {
            null
        }
    }
}