package kc.nullblank.farmersdelight.block.behavior.pie

import kc.nullblank.farmersdelight.block.behavior.PieBlock
import kc.nullblank.farmersdelight.registry.Items
import org.bukkit.inventory.ItemStack

object ApplePie : PieBlock() {
    override fun getPieSliceItem(): ItemStack {
        return try {
            Items.APPLE_PIE_SLICE.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}