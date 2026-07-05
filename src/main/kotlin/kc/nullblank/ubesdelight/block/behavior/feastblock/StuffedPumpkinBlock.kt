package kc.nullblank.ubesdelight.block.behavior.feastblock

import kc.nullblank.ubesdelight.block.behavior.FeastBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object StuffedPumpkinBlock : FeastBlock(false) {
    
    override fun getServingItem(state: NovaBlockState): ItemStack {
        return try {
            Items.STUFFED_PUMPKIN.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}