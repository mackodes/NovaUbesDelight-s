package kc.nullblank.ubesdelight.recipe.bakingmat

import kc.nullblank.ubesdelight.recipe.cuttingboard.ChanceResult
import kc.nullblank.ubesdelight.registry.RecipeTypes
import net.kyori.adventure.key.Key
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.RecipeChoice
import xyz.xenondevs.nova.world.item.recipe.MultiInputChoiceRecipe
import xyz.xenondevs.nova.world.item.recipe.MultiResultRecipe
import xyz.xenondevs.nova.world.item.recipe.NovaRecipe
import kotlin.random.Random

class BakingMatRecipe(
    override val id: Key,
    override val inputs: List<RecipeChoice>,
    val processingStages: List<RecipeChoice>,
    val chanceResults: List<ChanceResult>,
    val soundEvent: String
) : NovaRecipe, MultiInputChoiceRecipe, MultiResultRecipe {
    override val type = RecipeTypes.BAKING_MAT

    override val results: List<ItemStack>
        get() = chanceResults.map { it.getStack() }

    fun matches(inputStacks: List<ItemStack>): Boolean {
        if (inputStacks.size != inputs.size)
            return false

        val unused = inputStacks.toMutableList()
        for (choice in inputs) {
            val index = unused.indexOfFirst { choice.test(it) }
            if (index == -1)
                return false
            unused.removeAt(index)
        }

        return true
    }

    fun matchesProcessingStage(inputStack: ItemStack): Boolean =
        processingStages.any { it.test(inputStack) }

    fun nextProcessingStage(inputStack: ItemStack): ItemStack? {
        if (processingStages.isEmpty())
            return null

        val currentStage = processingStages.indexOfFirst { it.test(inputStack) }
        val nextStage = if (currentStage == -1) 0 else currentStage + 1
        if (nextStage >= processingStages.size)
            return null

        return processingStages[nextStage].itemStack.clone()
    }

    fun firstProcessingStage(): ItemStack? =
        processingStages.firstOrNull()?.itemStack?.clone()

    fun isFinalProcessingStage(inputStack: ItemStack): Boolean =
        processingStages.indexOfFirst { it.test(inputStack) } == processingStages.lastIndex

    fun rollResults(rand: Random, fortuneLevel: Int): List<ItemStack> =
        chanceResults.mapNotNull { result ->
            val stack = result.rollOutput(rand, fortuneLevel)
            stack.takeUnless { it.isEmpty }
        }
}
