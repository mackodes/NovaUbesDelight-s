package kc.nullblank.ubesdelight.block.behavior.feastblock

import kc.nullblank.ubesdelight.block.behavior.PieBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack

object LecheFlanFeastBlock : PieBlock() {
    override fun getPieSliceItem(): ItemStack {
        return try {
            Items.LECHE_FLAN.createItemStack()
        } catch (e: Exception) {
            ItemStack.empty()
        }
    }

    override fun getMaxBites(): Int = 5
}
