package kc.nullblank.ubesdelight.block.behavior.pie

import kc.nullblank.ubesdelight.block.behavior.PieBlock
import kc.nullblank.ubesdelight.registry.Items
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