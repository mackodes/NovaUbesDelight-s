package kc.nullblank.customcontent.block.behavior.wildcrop

import kc.nullblank.customcontent.block.behavior.WildcropBlock
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.util.item.toItemStack

class WildPotatoes : WildcropBlock() {
    override fun seedItem(): ItemStack? {
        return try {
            Material.POTATO.toItemStack()
        } catch (e : Exception) {
            null
        }
    }
}