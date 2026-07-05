package kc.nullblank.ubesdelight.block.behavior.pie

import kc.nullblank.ubesdelight.block.behavior.PieBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack

object UbeCake : PieBlock() {
    override fun getPieSliceItem(): ItemStack {
        return try {
            Items.UBE_CAKE_SLICE.createItemStack()
        } catch (e: Exception) {
            ItemStack.empty()
        }
    }
    
    override fun getMaxBites(): Int {
        return 7
    }
}
