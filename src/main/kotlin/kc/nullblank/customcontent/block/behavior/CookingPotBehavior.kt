package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.block.CookingPotSupport
import kc.nullblank.customcontent.registry.Blocks
import kc.nullblank.customcontent.registry.Tags
import kc.nullblank.customcontent.util.isTag
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.block.BlockFace
import org.bukkit.block.data.Lightable
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.util.novaBlock
import xyz.xenondevs.nova.util.novaBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState

object CookingPotBehavior : BlockBehavior {
    
    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        val blockFace = ctx[DefaultContextParamTypes.CLICKED_BLOCK_FACE]
        updateBlockState(pos, state.with(BlockStateProperties.SUPPORT, updateSupport(pos, blockFace))
            .with(BlockStateProperties.HEATED,updateHeated(pos)))
        
    }
    
    override fun handleNeighborChanged(pos: BlockPos, state: NovaBlockState) {
        updateBlockState(pos, state.with(BlockStateProperties.SUPPORT, updateSupport(pos))
            .with(BlockStateProperties.HEATED,updateHeated(pos)))
    }
    
    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE)
            return emptyList()
        return super.getDrops(pos, state, ctx)
    }
        
        
        private fun updateHeated(pos: BlockPos) : Boolean {
        val blockBelow = pos.below.block
        if (blockBelow.novaBlock == Blocks.STOVE) {
            return blockBelow.novaBlockState?.get(BlockStateProperties.LIT) == true
        }
        if (!blockBelow.isTag(Tags.HEAT_SOURCE) && !blockBelow.isTag(Tags.TRAY_HEAT_SOURCE))
            return false
        if (blockBelow.type == Material.SMOKER)
            return true
        
        val blockData = blockBelow.blockData
        return blockData !is Lightable || blockData.isLit
    }
    
    private fun updateSupport(pos: BlockPos, blockFace: BlockFace? = null) : CookingPotSupport{
        val isSuspended = !pos.add(0,1,0).block.isEmpty
        val isTray = pos.below.block.isTag(Tags.TRAY_HEAT_SOURCE) || pos.below.block.novaBlock == Blocks.STOVE
        
        if (isSuspended && isTray && blockFace != null) {
            return if (blockFace == BlockFace.DOWN) {
                CookingPotSupport.HANDLE
            } else {
                CookingPotSupport.TRAY
            }
        }
        else if (isSuspended) {
            return CookingPotSupport.HANDLE
        }
        else if (isTray) {
            return CookingPotSupport.TRAY
        }
        else {
            return CookingPotSupport.NONE
        }
    }
}
