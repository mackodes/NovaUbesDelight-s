package kc.nullblank.ubesdelight.block.behavior

import kc.nullblank.ubesdelight.block.BlockStateProperties
import kc.nullblank.ubesdelight.registry.Blocks
import kc.nullblank.ubesdelight.registry.Items
import kc.nullblank.ubesdelight.util.getCraftingRemainingItem
import kc.nullblank.ubesdelight.util.getItemId
import kc.nullblank.ubesdelight.util.hasCraftingRemainingItem
import kc.nullblank.ubesdelight.util.safeGive
import org.bukkit.GameMode
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.block.BlockFace
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockBreak
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties

class LeafFeastBlock(
    private val servingItem: () -> ItemStack,
    private val maxServings: Int = 6,
    private val halfItemId: String? = null
) : BlockBehavior {

    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        val placedItemId = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK]
            ?.getItemId()
            ?.substringAfter(':')
        val servings = if (placedItemId == halfItemId) {
            3.coerceAtMost(maxServings)
        } else {
            maxServings
        }
        updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings))
    }

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val hand = ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: return false
        val held = player.inventory.getItem(hand)
        val servings = state[BlockStateProperties.SERVINGS] ?: maxServings
        val serving = servingItem()

        if (!held.isEmpty && held.getItemId() == serving.getItemId() && servings < maxServings) {
            updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings + 1))
            if (player.gameMode != GameMode.CREATIVE) {
                val remainder = held.getCraftingRemainingItem()
                held.subtract()
                if (!remainder.isEmpty)
                    player.safeGive(remainder)
            }
            pos.world.playSound(pos.location, Sound.BLOCK_AZALEA_LEAVES_PLACE, SoundCategory.BLOCKS, 0.8f, 0.7f)
            return true
        }

        if (servings > 0 && canTakeServing(held, serving)) {
            if (player.gameMode != GameMode.CREATIVE && serving.hasCraftingRemainingItem())
                held.subtract()

            if (servings > 1) {
                updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings - 1))
            } else {
                val facing = state[DefaultBlockStateProperties.FACING] ?: BlockFace.NORTH
                updateBlockState(pos, Blocks.LEAF_FEAST.defaultBlockState
                    .with(DefaultBlockStateProperties.FACING, facing))
            }

            if (player.gameMode != GameMode.CREATIVE)
                player.safeGive(serving)
            pos.world.playSound(pos.location, Sound.BLOCK_AZALEA_LEAVES_BREAK, SoundCategory.BLOCKS, 0.8f, 0.8f)
            return true
        }

        return false
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE)
            return emptyList()

        val drops = mutableListOf(Items.LEAF_FEAST.createItemStack())
        val serving = servingItem()
        if (!serving.hasCraftingRemainingItem()) {
            repeat((state[BlockStateProperties.SERVINGS] ?: 0).coerceIn(0, maxServings)) {
                drops += serving.clone()
            }
        }
        return drops
    }

    private fun canTakeServing(held: ItemStack, serving: ItemStack): Boolean {
        if (!serving.hasCraftingRemainingItem())
            return held.isEmpty

        return held.isSimilar(serving.getCraftingRemainingItem())
    }
}
