package kc.nullblank.ubesdelight.block.behavior.crop

import kc.nullblank.ubesdelight.block.behavior.CropBlock
import kc.nullblank.ubesdelight.registry.Blocks
import kc.nullblank.ubesdelight.registry.Items
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.item.NovaItem

object LemongrassLeafCrop : CropBlock() {
    override fun resultItem(): NovaItem? = try {
        Items.LEMONGRASS
    } catch (e: Exception) {
        null
    }

    override fun seedItem(): NovaItem? = try {
        Items.LEMONGRASS_SEEDS
    } catch (e: Exception) {
        null
    }

    override fun canSurvive(state: NovaBlockState, pos: BlockPos): Boolean {
        val stalkState = pos.below.novaBlockState ?: return false
        return stalkState.block == Blocks.LEMONGRASS_STALK_CROP && isMaxAge(stalkState)
    }

    override fun mayPlaceOn(pos: BlockPos, state: NovaBlockState): Boolean {
        val stalkState = pos.novaBlockState ?: return false
        return stalkState.block == Blocks.LEMONGRASS_STALK_CROP && isMaxAge(stalkState)
    }
}
