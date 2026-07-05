package kc.nullblank.ubesdelight.block.behavior

import kc.nullblank.ubesdelight.block.BlockStateProperties
import kc.nullblank.ubesdelight.util.getItemId
import kc.nullblank.ubesdelight.util.safeGive
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState

class DrinkableFeast(
    private val servingItem: () -> ItemStack
) : BlockBehavior {
    private val maxServings = 4

    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, maxServings))
    }

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val hand = ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: return false
        val held = player.inventory.getItem(hand)
        val servings = state[BlockStateProperties.SERVINGS] ?: maxServings
        val serving = servingItem()

        if (held.type == Material.GLASS_BOTTLE && servings > 0) {
            updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings - 1))
            if (player.gameMode != GameMode.CREATIVE) {
                held.subtract()
                player.safeGive(serving)
            }
            pos.world.playSound(pos.location, Sound.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 0.8f, 0.8f)
            return true
        }

        if (!held.isEmpty && held.getItemId() == serving.getItemId() && servings < maxServings) {
            updateBlockState(pos, state.with(BlockStateProperties.SERVINGS, servings + 1))
            if (player.gameMode != GameMode.CREATIVE) {
                held.subtract()
                player.safeGive(ItemStack(Material.GLASS_BOTTLE))
            }
            pos.world.playSound(pos.location, Sound.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS, 0.8f, 0.8f)
            return true
        }

        return false
    }
}
