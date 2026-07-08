package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.tileentity.Cabinet
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.cbf.Compound
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockBreak
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.format.WorldDataManager

object CabinetBlock : BlockBehavior {

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        ensureTileEntity(pos, state)
        return false
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
        ensureTileEntity(pos, state)
        return emptyList()
    }

    private fun ensureTileEntity(pos: BlockPos, state: NovaBlockState): Cabinet {
        val tileEntity = WorldDataManager.getTileEntity(pos)
        if (tileEntity is Cabinet) {
            return tileEntity
        }

        return Cabinet(pos, state, Compound()).also { WorldDataManager.setTileEntity(pos, it) }
    }
}
