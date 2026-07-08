package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.block.data.Ageable
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.util.item.toItemStack
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.format.WorldDataManager
import kotlin.random.Random

object RichSoilFarmland : BlockBehavior {
    override fun handleNeighborChanged(pos: BlockPos, state: NovaBlockState) {
        if (canKeepFarmland(pos)) return
        turnToRichSoil(pos)
    }

    override fun ticksRandomly(state: NovaBlockState): Boolean = true

    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        boostCrop(pos.add(0, 1, 0))
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE) {
            return emptyList()
        }
        return listOf(Blocks.RICH_SOIL.item?.createItemStack() ?: Material.DIRT.toItemStack())
    }

    private fun turnToRichSoil(pos: BlockPos) {
        val context = Context.intention(DefaultContextIntentions.BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, pos)
            .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, Blocks.RICH_SOIL.defaultBlockState)
            .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
            .build()
        BlockUtils.placeBlock(context)
    }

    private fun boostCrop(pos: BlockPos) {
        if (Random.nextInt(4) != 0) return

        val novaState = WorldDataManager.getBlockState(pos)
        if (novaState != null) {
            val age = novaState[BlockStateProperties.AGE]
            val maxAge = novaState[BlockStateProperties.MAX_AGE]
            if (age != null && maxAge != null && age < maxAge) {
                updateBlockState(pos, novaState.with(BlockStateProperties.AGE, age + 1))
                showGrowth(pos)
            }
            return
        }

        val data = pos.block.blockData
        if (data is Ageable && data.age < data.maximumAge) {
            data.age += 1
            pos.block.blockData = data
            showGrowth(pos)
        }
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

    private fun showGrowth(pos: BlockPos) {
        pos.world.spawnParticle(Particle.HAPPY_VILLAGER, pos.x + 0.5, pos.y + 0.6, pos.z + 0.5, 5, 0.25, 0.25, 0.25, 0.02)
    }
}
