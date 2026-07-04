package kc.nullblank.customcontent.block.behavior.pie

import kc.nullblank.customcontent.block.behavior.PieBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack

object ChocolatePie : PieBlock() {
    override fun getPieSliceItem(): ItemStack {
        return try {
            Items.CHOCOLATE_PIE_SLICE.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}