package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Sounds
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.meta.Damageable
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.util.damageToolBreakBlock
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.item.tool.ToolCategory
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import kotlin.random.Random

object StoveBlock : BlockBehavior {
    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        updateBlockState(pos, state.with(BlockStateProperties.LIT, true))
    }

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val hand = ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: EquipmentSlot.HAND
        val item = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK]
        val lit = state[BlockStateProperties.LIT] == true

        if (!lit && item?.type in setOf(Material.FLINT_AND_STEEL, Material.FIRE_CHARGE)) {
            updateBlockState(pos, state.with(BlockStateProperties.LIT, true))
            pos.world.playSound(pos.location, Sound.ITEM_FLINTANDSTEEL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f)
            if (player.gameMode != GameMode.CREATIVE) {
                if (item?.type == Material.FIRE_CHARGE) {
                    item.subtract()
                } else if (item?.itemMeta is Damageable) {
                    player.damageToolBreakBlock()
                }
            }
            player.swingHand(hand)
            return true
        }

        if (lit && item != null && ToolCategory.ofItem(item).contains(VanillaToolCategories.SHOVEL)) {
            updateBlockState(pos, state.with(BlockStateProperties.LIT, false))
            pos.world.playSound(pos.location, Sound.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 0.8f, 1.0f)
            if (player.gameMode != GameMode.CREATIVE && item.itemMeta is Damageable) {
                player.damageToolBreakBlock()
            }
            player.swingHand(hand)
            return true
        }

        return false
    }

    override fun ticksRandomly(state: NovaBlockState): Boolean {
        return state[BlockStateProperties.LIT] == true
    }

    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        if (state[BlockStateProperties.LIT] != true) return

        if (Random.nextFloat() < 0.35f) {
            pos.world.spawnParticle(
                Particle.SMALL_FLAME,
                pos.x + 0.5,
                pos.y + 1.03,
                pos.z + 0.5,
                1,
                0.18,
                0.03,
                0.18,
                0.01
            )
        }

        if (Random.nextFloat() < 0.18f) {
            pos.world.playSound(pos.location, Sounds.BLOCK_STOVE_CRACKLE, SoundCategory.BLOCKS, 0.4f, 1.0f)
        }
    }
}
