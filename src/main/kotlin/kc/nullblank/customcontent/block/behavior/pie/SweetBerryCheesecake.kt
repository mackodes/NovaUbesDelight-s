package kc.nullblank.customcontent.block.behavior.pie

import kc.nullblank.customcontent.block.behavior.PieBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack

object SweetBerryCheesecake : PieBlock() {
    override fun getPieSliceItem(): ItemStack {
        return try {
            Items.SWEET_BERRY_CHEESECAKE_SLICE.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}