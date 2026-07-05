package kc.nullblank.ubesdelight.block.behavior.feastblock

import kc.nullblank.ubesdelight.block.behavior.FeastBlock
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object HoneyGlazedHamBlock : FeastBlock(true) {
    
    override fun getServingItem(state: NovaBlockState): ItemStack {
        return try {
            Items.HONEY_GLAZED_HAM.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}