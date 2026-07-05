package kc.nullblank.ubesdelight.recipe.bakingmat

import kc.nullblank.ubesdelight.registry.GuiTextures
import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import xyz.xenondevs.invui.gui.Gui
import xyz.xenondevs.invui.item.Item
import xyz.xenondevs.nova.ui.menu.explorer.recipes.createRecipeChoiceItem
import xyz.xenondevs.nova.ui.menu.explorer.recipes.group.RecipeGroup
import xyz.xenondevs.nova.util.item.toItemStack

object BakingMatRecipeGroup : RecipeGroup<BakingMatRecipe>() {
    override val priority = 4
    override val icon = Items.BAKING_MAT_BAMBOO.clientsideProvider
    override val texture = GuiTextures.CUTTING_BOARD_RECIPE

    override fun createGui(recipe: BakingMatRecipe): Gui {
        val inputChoices: List<Item> = recipe.inputs.map { createRecipeChoiceItem(it) as Item }
        val resultStacks = recipe.chanceResults.map { it.getStack() }

        fun result(index: Int): ItemStack =
            resultStacks.getOrNull(index) ?: Material.AIR.toItemStack()

        val builder = Gui.builder()
            .setStructure(
                "a b c . . . . . .",
                "d e f . t . r s .",
                "g h i . . . u v ."
            )

        listOf('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i').forEachIndexed { index, slot ->
            val input = inputChoices.getOrNull(index)
            if (input != null)
                builder.addIngredient(slot, input)
            else
                builder.addIngredient(slot, Material.AIR.toItemStack())
        }

        return builder
            .addIngredient('t', Items.ROLLING_PIN_WOOD.createItemStack())
            .addIngredient('r', result(0))
            .addIngredient('s', result(1))
            .addIngredient('u', result(2))
            .addIngredient('v', result(3))
            .build()
    }
}
