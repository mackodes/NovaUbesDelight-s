package kc.nullblank.customcontent.block.behavior.feastblock

import kc.nullblank.customcontent.block.behavior.FeastBlock
import kc.nullblank.customcontent.registry.Items
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object GleamingSaladBlock : FeastBlock(true) {
    override fun getServingItem(state: NovaBlockState): ItemStack {
        return try {
            Items.GLEAMING_SALAD.createItemStack()
        } catch (e: Exception) {
            ItemStack.empty()
        }
    }
}
