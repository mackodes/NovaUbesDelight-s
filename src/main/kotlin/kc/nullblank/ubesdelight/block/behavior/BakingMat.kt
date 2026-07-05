package kc.nullblank.ubesdelight.block.behavior

import kc.nullblank.ubesdelight.recipe.bakingmat.BakingMatRecipe
import kc.nullblank.ubesdelight.registry.RecipeTypes
import kc.nullblank.ubesdelight.util.getCraftingRemainingItem
import kc.nullblank.ubesdelight.util.isRollingPin
import kc.nullblank.ubesdelight.util.random
import kc.nullblank.ubesdelight.util.safeGive
import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.block.BlockFace
import org.bukkit.enchantments.Enchantment
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.joml.Matrix4f
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockBreak
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.center
import xyz.xenondevs.nova.util.playSoundNearby
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties
import xyz.xenondevs.nova.world.item.recipe.RecipeManager

object BakingMat : BlockBehavior {
    private const val DISPLAY_TAG = "ubesdelight:baking_mat"
    private const val MAX_ITEMS = 9

    private val offsets = listOf(
        0.0 to 0.0,
        0.25 to 0.0,
        -0.25 to 0.0,
        0.0 to 0.25,
        0.0 to -0.25,
        0.25 to 0.25,
        -0.25 to 0.25,
        0.25 to -0.25,
        -0.25 to -0.25
    )

    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER]
        val tool = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: ItemStack.empty()
        val facing = state[DefaultBlockStateProperties.FACING]

        if (tool.isEmpty) {
            retrieveLastItem(pos, player)
            return true
        }

        if (tool.isRollingPin()) {
            if (player != null)
                rollRecipe(pos, player, tool, facing)
            return true
        }

        if (findItemDisplays(pos).size >= MAX_ITEMS)
            return false

        placeItem(tool.asOne(), pos, facing)
        if (player != null && player.gameMode != GameMode.CREATIVE)
            tool.subtract()
        return true
    }

    override fun handleBreak(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockBreak>) {
        retrieveAllItems(pos)
    }

    private fun rollRecipe(pos: BlockPos, player: Player, tool: ItemStack, facing: BlockFace?) {
        val displays = findItemDisplays(pos)
        if (displays.isEmpty())
            return

        val displayStacks = displays.map { it.itemStack }
        val recipes = getMatchingRecipes(displayStacks)
        if (recipes.isEmpty())
            return

        val recipe = recipes.first()
        val fortuneLevel = tool.getEnchantmentLevel(Enchantment.FORTUNE)

        if (recipe.processingStages.isNotEmpty()) {
            processStagedRecipe(pos, player, recipe, displays, tool, facing, fortuneLevel)
        } else {
            finishRecipe(pos, player, recipe, displays, tool, facing, fortuneLevel, includeRemainders = true)
        }
    }

    private fun processStagedRecipe(
        pos: BlockPos,
        player: Player,
        recipe: BakingMatRecipe,
        displays: List<ItemDisplay>,
        tool: ItemStack,
        facing: BlockFace?,
        fortuneLevel: Int
    ) {
        if (displays.size == 1 && recipe.matchesProcessingStage(displays.first().itemStack)) {
            if (recipe.isFinalProcessingStage(displays.first().itemStack)) {
                finishRecipe(pos, player, recipe, displays, tool, facing, fortuneLevel, includeRemainders = false)
                return
            }

            val next = recipe.nextProcessingStage(displays.first().itemStack) ?: return
            displays.first().remove()
            placeItem(next.asOne(), pos, facing)
            playProcessingEffects(pos, tool)
            damageTool(player, tool)
            return
        }

        val firstStage = recipe.firstProcessingStage() ?: return
        val remainders = displays.map { it.itemStack.getCraftingRemainingItem() }.filterNot { it.isEmpty }
        displays.forEach { it.remove() }
        remainders.forEach { pos.world.dropItem(getDropLocation(pos, facing), it) }
        placeItem(firstStage.asOne(), pos, facing)
        playProcessingEffects(pos, tool)
        damageTool(player, tool)
    }

    private fun finishRecipe(
        pos: BlockPos,
        player: Player,
        recipe: BakingMatRecipe,
        displays: List<ItemDisplay>,
        tool: ItemStack,
        facing: BlockFace?,
        fortuneLevel: Int,
        includeRemainders: Boolean
    ) {
        val results = recipe.rollResults(pos.world.random(), fortuneLevel).toMutableList()
        if (includeRemainders)
            results += displays.map { it.itemStack.getCraftingRemainingItem() }.filterNot { it.isEmpty }

        displays.forEach { it.remove() }
        results.forEach { pos.world.dropItem(getDropLocation(pos, facing), it) }
        playProcessingEffects(pos, tool, recipe.soundEvent.ifBlank { null })
        damageTool(player, tool)
    }

    private fun getMatchingRecipes(inputStacks: List<ItemStack>): List<BakingMatRecipe> =
        RecipeManager.novaRecipes[RecipeTypes.BAKING_MAT]?.values?.asSequence()
            ?.map { it as BakingMatRecipe }
            ?.filter { it.matches(inputStacks) || (inputStacks.size == 1 && it.matchesProcessingStage(inputStacks.first())) }
            ?.toList() ?: emptyList()

    private fun placeItem(item: ItemStack, pos: BlockPos, facing: BlockFace?) {
        val index = findItemDisplays(pos).size.coerceAtMost(MAX_ITEMS - 1)
        val displayPos = getDisplayLocation(pos, index, facing)
        val transformation = Matrix4f(0.35f, 0f, 0f, 0.5f, 0f, 0f, -0.35f, 0.75f, 0f, 0.35f, 0f, 0.5f, 0f, 0f, 0f, 1f)

        val facingRotation = when (facing) {
            BlockFace.NORTH -> transformation.rotateLocalY(Math.toRadians(180.0).toFloat())
            BlockFace.WEST -> transformation.rotateLocalY(Math.toRadians(-90.0).toFloat())
            BlockFace.EAST -> transformation.rotateLocalY(Math.toRadians(90.0).toFloat())
            else -> transformation
        }

        pos.world.spawn(displayPos, ItemDisplay::class.java) { entity ->
            entity.addScoreboardTag(DISPLAY_TAG)
            entity.addScoreboardTag("$DISPLAY_TAG:${pos.x}:${pos.y}:${pos.z}")
            entity.isPersistent = true
            entity.setItemStack(item)
            entity.itemDisplayTransform = ItemDisplay.ItemDisplayTransform.FIXED
            entity.setTransformationMatrix(facingRotation)
        }
        pos.playSound(Sound.BLOCK_WOOL_PLACE, 0.8f, 1f)
    }

    private fun retrieveLastItem(pos: BlockPos, player: Player?) {
        val display = findItemDisplays(pos).lastOrNull() ?: return
        val itemStack = display.itemStack
        display.remove()
        if (player != null) {
            player.safeGive(itemStack)
            pos.playSound(Sound.BLOCK_WOOL_BREAK, 0.8f, 1f)
        } else {
            pos.world.dropItem(getDisplayCenter(pos), itemStack)
        }
    }

    private fun retrieveAllItems(pos: BlockPos) {
        findItemDisplays(pos).forEach { display ->
            pos.world.dropItem(getDisplayCenter(pos), display.itemStack)
            display.remove()
        }
    }

    private fun findItemDisplays(pos: BlockPos): List<ItemDisplay> =
        pos.world.getNearbyEntities(getDisplayCenter(pos), 0.8, 0.5, 0.8)
            .filterIsInstance<ItemDisplay>()
            .filter { it.scoreboardTags.contains(DISPLAY_TAG) && it.scoreboardTags.contains("$DISPLAY_TAG:${pos.x}:${pos.y}:${pos.z}") }
            .sortedBy { it.location.distanceSquared(getDisplayCenter(pos)) }

    private fun getDisplayLocation(pos: BlockPos, index: Int, facing: BlockFace?): Location {
        val (xOffset, zOffset) = rotateOffset(offsets[index], facing)
        return getDisplayCenter(pos).add(xOffset, 0.0, zOffset)
    }

    private fun getDisplayCenter(pos: BlockPos): Location =
        pos.location.center().add(0.0, 0.04, 0.0)

    private fun getDropLocation(pos: BlockPos, facing: BlockFace?): Location =
        when (facing) {
            BlockFace.NORTH -> getDisplayCenter(pos).add(0.0, 0.15, -0.35)
            BlockFace.EAST -> getDisplayCenter(pos).add(0.35, 0.15, 0.0)
            BlockFace.SOUTH -> getDisplayCenter(pos).add(0.0, 0.15, 0.35)
            BlockFace.WEST -> getDisplayCenter(pos).add(-0.35, 0.15, 0.0)
            else -> getDisplayCenter(pos).add(0.0, 0.15, 0.0)
        }

    private fun rotateOffset(offset: Pair<Double, Double>, facing: BlockFace?): Pair<Double, Double> =
        when (facing) {
            BlockFace.NORTH -> -offset.first to -offset.second
            BlockFace.EAST -> -offset.second to offset.first
            BlockFace.WEST -> offset.second to -offset.first
            else -> offset
        }

    private fun playProcessingEffects(pos: BlockPos, tool: ItemStack, sound: String? = null) {
        if (sound != null)
            pos.playSound(sound, SoundCategory.BLOCKS, 1f, 1f)
        else
            pos.location.playSoundNearby(Sound.BLOCK_WOOD_BREAK, SoundCategory.BLOCKS, 1f, 0.8f)

        pos.world.spawnParticle(Particle.ITEM, getDisplayCenter(pos).add(0.0, 0.08, 0.0), 6, 0.08, 0.04, 0.08, 0.0, tool.asOne())
    }

    private fun damageTool(player: Player, tool: ItemStack) {
        if (player.gameMode != GameMode.CREATIVE)
            tool.damage(1, player)
    }
}
