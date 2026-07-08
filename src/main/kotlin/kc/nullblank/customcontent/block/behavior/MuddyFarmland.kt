package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.item.toItemStack
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.format.WorldDataManager

object MuddyFarmland : BlockBehavior {
    //TODO implement breaking to mud logic
    override fun handleNeighborChanged(pos: BlockPos, state: NovaBlockState) {
        if (canKeepFarmland(pos)) return
        val context = Context.intention(DefaultContextIntentions.BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, pos)
            .param(DefaultContextParamTypes.BLOCK_TYPE_VANILLA, Material.MUD)
            .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
            .build()
        BlockUtils.placeBlock(context)
    }
    
    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE)
            return emptyList()
        return listOf(Material.MUD.toItemStack())
    }

    private fun canKeepFarmland(pos: BlockPos): Boolean {
        val abovePos = pos.add(0, 1, 0)
        if (isCropState(WorldDataManager.getBlockState(abovePos))) {
            return true
        }

        val aboveBlock = abovePos.block
        return aboveBlock.isPassable || aboveBlock.isEmpty || aboveBlock.type == Material.TRIPWIRE
    }

    private fun isCropState(state: NovaBlockState?): Boolean {
        return state?.let { it[BlockStateProperties.AGE] != null && it[BlockStateProperties.MAX_AGE] != null } == true
    }
    
}
