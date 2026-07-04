package kc.nullblank.customcontent.block.behavior.feastblock

import kc.nullblank.customcontent.block.behavior.FeastBlock
import kc.nullblank.customcontent.registry.Items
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