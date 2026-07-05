package kc.nullblank.ubesdelight.block.behavior.crop

import kc.nullblank.ubesdelight.block.behavior.CropBlock
import kc.nullblank.ubesdelight.registry.Blocks
import kc.nullblank.ubesdelight.registry.Items
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.placeBlock
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.item.NovaItem

object LemongrassStalkCrop : CropBlock() {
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

    override fun growCrop(pos: BlockPos, state: NovaBlockState, amount: Int) {
        val age = getAge(state)
        val maxAge = getMaxAge(state)
        if (age >= maxAge) {
            growLeaf(pos)
            return
        }

        super.growCrop(pos, state, amount)
        if ((age + amount) >= maxAge)
            growLeaf(pos)
    }

    private fun growLeaf(pos: BlockPos) {
        val leafPos = pos.add(0, 1, 0)
        if (!leafPos.block.isEmpty || leafPos.novaBlockState != null)
            return

        val ctx = Context.intention(BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, leafPos)
            .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, Blocks.LEMONGRASS_LEAF_CROP.defaultBlockState)
            .build()
        placeBlock(ctx)
    }
}
