package kc.nullblank.farmersdelight.registry

import kc.nullblank.farmersdelight.NovaFarmersDelight.registerRecipeType
import kc.nullblank.farmersdelight.recipe.cookingpot.CookingPotRecipe
import kc.nullblank.farmersdelight.recipe.cookingpot.CookingPotRecipeDeserializer
import kc.nullblank.farmersdelight.recipe.cookingpot.CookingPotRecipeGroup
import kc.nullblank.farmersdelight.recipe.cuttingboard.CuttingBoardRecipe
import kc.nullblank.farmersdelight.recipe.cuttingboard.CuttingBoardRecipeDeserializer
import kc.nullblank.farmersdelight.recipe.cuttingboard.CuttingBoardRecipeGroup
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Init(stage = InitStage.POST_WORLD)
object RecipeTypes {
    val COOKING_POT = registerRecipeType("cooking_pot", CookingPotRecipe::class, CookingPotRecipeGroup, CookingPotRecipeDeserializer)
    val CUTTING_BOARD = registerRecipeType("cutting_board", CuttingBoardRecipe::class, CuttingBoardRecipeGroup, CuttingBoardRecipeDeserializer)
}