package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.tileentity.Skillet
import xyz.xenondevs.cbf.Compound
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockBreak
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.format.WorldDataManager

object SkilletBlock : BlockBehavior {

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        return ensureTileEntity(pos, state).handleRightClick(ctx)
    }

    override fun handleBreak(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockBreak>) {
        ensureTileEntity(pos, state)
    }

    private fun ensureTileEntity(pos: BlockPos, state: NovaBlockState): Skillet {
        val tileEntity = WorldDataManager.getTileEntity(pos)
        if (tileEntity is Skillet) {
            return tileEntity
        }

        return Skillet(pos, state, Compound()).also { WorldDataManager.setTileEntity(pos, it) }
    }
}
