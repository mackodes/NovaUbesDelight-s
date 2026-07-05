package kc.nullblank.ubesdelight.block.behavior

import kc.nullblank.ubesdelight.block.BlockStateProperties
import kc.nullblank.ubesdelight.util.getItemId
import kc.nullblank.ubesdelight.util.safeGive
import org.bukkit.GameMode
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockBreak
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.integration.customitems.CustomItemServiceManager.removeBlock
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState

class GlassCupBlock(
    private val servingItem: () -> ItemStack
) : BlockBehavior {
    private val maxServings = 3

    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, 0))
    }

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val hand = ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: return false
        val held = player.inventory.getItem(hand)
        val servings = state[BlockStateProperties.SERVINGS] ?: 0
        val serving = servingItem()

        if (!held.isEmpty && held.getItemId() == serving.getItemId() && servings < maxServings) {
            updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings + 1))
            if (player.gameMode != GameMode.CREATIVE)
                held.subtract()
            pos.world.playSound(pos.location, Sound.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS, 0.8f, 0.6f)
            return true
        }

        if (held.isEmpty) {
            if (servings == 0) {
                removeBlock(pos.block, false)
            } else {
                updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings - 1))
            }

            if (player.gameMode != GameMode.CREATIVE)
                player.safeGive(serving)
            pos.world.playSound(pos.location, Sound.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS, 0.8f, 0.8f)
            return true
        }

        return false
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE)
            return emptyList()

        val servings = (state[BlockStateProperties.SERVINGS] ?: 0).coerceIn(0, maxServings)
        val serving = servingItem()
        return List(servings + 1) { serving.clone() }
    }
}
