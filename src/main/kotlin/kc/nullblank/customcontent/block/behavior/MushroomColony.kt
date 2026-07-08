package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockPlace
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.util.novaBlock
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import kotlin.random.Random

class MushroomColony(private val mushroom: Material) : BlockBehavior {
    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val item = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: return false
        if (item.type != Material.BONE_MEAL || isMaxAge(state)) return false

        if (player.gameMode != GameMode.CREATIVE) {
            item.subtract()
        }

        grow(pos, state, Random.nextInt(1, 3))
        pos.world.spawnParticle(Particle.HAPPY_VILLAGER, pos.x + 0.5, pos.y + 0.5, pos.z + 0.5, 8, 0.25, 0.25, 0.25, 0.02)
        pos.world.playSound(pos.location, Sound.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f)
        player.swingHand(ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: EquipmentSlot.HAND)
        return true
    }

    override fun ticksRandomly(state: NovaBlockState): Boolean {
        return !isMaxAge(state)
    }

    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        if (!canSurvive(pos)) {
            breakBlock(pos)
            return
        }

        if (Random.nextInt(4) == 0) {
            grow(pos, state, 1)
        }
    }

    override fun handleNeighborChanged(pos: BlockPos, state: NovaBlockState) {
        if (!canSurvive(pos)) {
            breakBlock(pos)
        }
    }

    override suspend fun canPlace(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockPlace>): Boolean {
        return pos.block.isEmpty && canSurvive(pos)
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE) {
            return emptyList()
        }

        val age = state[BlockStateProperties.AGE] ?: 0
        return listOf(ItemStack(mushroom, (age + 1).coerceIn(1, 4)))
    }

    private fun canSurvive(pos: BlockPos): Boolean {
        return pos.below.block.novaBlock == Blocks.RICH_SOIL
    }

    private fun isMaxAge(state: NovaBlockState): Boolean {
        return (state[BlockStateProperties.AGE] ?: 0) >= (state[BlockStateProperties.MAX_AGE] ?: 3)
    }

    private fun grow(pos: BlockPos, state: NovaBlockState, amount: Int) {
        val age = state[BlockStateProperties.AGE] ?: 0
        val maxAge = state[BlockStateProperties.MAX_AGE] ?: 3
        updateBlockState(pos, state.with(BlockStateProperties.AGE, (age + amount).coerceAtMost(maxAge)))
    }

    private fun breakBlock(pos: BlockPos) {
        val context = Context.intention(DefaultContextIntentions.BlockBreak)
            .param(DefaultContextParamTypes.BLOCK_POS, pos)
            .param(DefaultContextParamTypes.BLOCK_BREAK_EFFECTS, true)
            .build()
        BlockUtils.breakBlockNaturally(context)
    }
}
