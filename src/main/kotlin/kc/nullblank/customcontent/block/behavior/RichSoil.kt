package kc.nullblank.customcontent.block.behavior

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.block.data.Ageable
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.Damageable
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.util.damageToolBreakBlock
import xyz.xenondevs.nova.util.item.toItemStack
import xyz.xenondevs.nova.util.novaBlock
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.item.tool.ToolCategory
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import kotlin.random.Random

object RichSoil : BlockBehavior {
    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val tool = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: return false
        val above = pos.add(0, 1, 0).block

        if (!ToolCategory.ofItem(tool).contains(VanillaToolCategories.HOE) || !above.isEmpty) {
            return false
        }

        val context = Context.intention(DefaultContextIntentions.BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, pos)
            .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, Blocks.RICH_SOIL_FARMLAND.defaultBlockState)
            .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
            .build()
        BlockUtils.placeBlock(context)
        pos.world.playSound(pos.location, Sound.ITEM_HOE_TILL, SoundCategory.BLOCKS, 1.0f, 1.0f)

        if (player.gameMode != GameMode.CREATIVE && tool.itemMeta is Damageable) {
            player.damageToolBreakBlock()
        }
        player.swingHand(ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: EquipmentSlot.HAND)
        return true
    }

    override fun ticksRandomly(state: NovaBlockState): Boolean = true

    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        val above = pos.add(0, 1, 0)
        val aboveBlock = above.block

        when (aboveBlock.type) {
            Material.BROWN_MUSHROOM -> tryGrowMushroomColony(above, Blocks.BROWN_MUSHROOM_COLONY)
            Material.RED_MUSHROOM -> tryGrowMushroomColony(above, Blocks.RED_MUSHROOM_COLONY)
            else -> boostCrop(above)
        }
    }

    override fun getDrops(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockBreak>): List<ItemStack> {
        if (!ctx[DefaultContextParamTypes.BLOCK_DROPS] || ctx[DefaultContextParamTypes.SOURCE_PLAYER]?.gameMode == GameMode.CREATIVE) {
            return emptyList()
        }
        return listOf(state.block.item?.createItemStack() ?: Material.DIRT.toItemStack())
    }

    private fun tryGrowMushroomColony(pos: BlockPos, colony: xyz.xenondevs.nova.world.block.NovaBlock) {
        if (Random.nextInt(3) != 0) return
        val context = Context.intention(DefaultContextIntentions.BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, pos)
            .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, colony.defaultBlockState)
            .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
            .build()
        BlockUtils.placeBlock(context)
    }

    private fun boostCrop(pos: BlockPos) {
        if (Random.nextInt(4) != 0) return

        val novaState = pos.novaBlockState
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

    private fun showGrowth(pos: BlockPos) {
        pos.world.spawnParticle(Particle.HAPPY_VILLAGER, pos.x + 0.5, pos.y + 0.6, pos.z + 0.5, 5, 0.25, 0.25, 0.25, 0.02)
    }
}
