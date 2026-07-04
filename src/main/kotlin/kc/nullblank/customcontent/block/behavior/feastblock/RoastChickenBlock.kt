package kc.nullblank.customcontent.block.behavior.feastblock

import kc.nullblank.customcontent.block.behavior.FeastBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object RoastChickenBlock : FeastBlock(true) {
    
    override fun getServingItem(state: NovaBlockState): ItemStack {
        return try {
            Items.ROAST_CHICKEN.createItemStack()
        } catch (e : Exception) {
            ItemStack.empty()
        }
    }
}