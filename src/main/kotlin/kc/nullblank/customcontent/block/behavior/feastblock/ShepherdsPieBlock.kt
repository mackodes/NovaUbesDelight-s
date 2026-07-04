package kc.nullblank.farmersdelight.block.behavior.feastblock

import kc.nullblank.farmersdelight.block.behavior.FeastBlock
import kc.nullblank.farmersdelight.registry.Items
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object ShepherdsPieBlock : FeastBlock(true) {
    
    override fun getServingItem(state: NovaBlockState): ItemStack {
        return try {
            Items.SHEPHERDS_PIE.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}