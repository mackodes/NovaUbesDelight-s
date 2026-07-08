package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import kotlin.random.Random

object OrganicCompost : BlockBehavior {
    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>) {
        updateBlockState(pos, state.with(BlockStateProperties.COMPOSTING, 0))
    }

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val item = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: return false
        if (item.type != Material.BONE_MEAL) return false

        if (player.gameMode != GameMode.CREATIVE) {
            item.subtract()
        }

        advance(pos, state, Random.nextInt(1, 3))
        pos.world.spawnParticle(Particle.HAPPY_VILLAGER, pos.x + 0.5, pos.y + 1.0, pos.z + 0.5, 12, 0.4, 0.25, 0.4, 0.05)
        pos.world.playSound(pos.location, Sound.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f)
        return true
    }

    override fun ticksRandomly(state: NovaBlockState): Boolean = true

    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        if ((state[BlockStateProperties.COMPOSTING] ?: 0) >= 7) {
            advance(pos, state, 0)
            return
        }

        if (Random.nextInt(3) == 0) {
            advance(pos, state, 1)
        }
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE) {
            return emptyList()
        }

        return listOf(state.block.item?.createItemStack() ?: ItemStack(Material.DIRT))
    }

    private fun advance(pos: BlockPos, state: NovaBlockState, amount: Int) {
        val next = ((state[BlockStateProperties.COMPOSTING] ?: 0) + amount).coerceAtMost(7)
        if (next >= 7) {
            val context = Context.intention(DefaultContextIntentions.BlockPlace)
                .param(DefaultContextParamTypes.BLOCK_POS, pos)
                .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, Blocks.RICH_SOIL.defaultBlockState)
                .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
                .build()
            BlockUtils.placeBlock(context)
        } else {
            updateBlockState(pos, state.with(BlockStateProperties.COMPOSTING, next))
        }
    }
}
