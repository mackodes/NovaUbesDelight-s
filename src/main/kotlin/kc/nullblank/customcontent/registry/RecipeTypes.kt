package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.registerRecipeType
import kc.nullblank.customcontent.recipe.cookingpot.CookingPotRecipe
import kc.nullblank.customcontent.recipe.cookingpot.CookingPotRecipeDeserializer
import kc.nullblank.customcontent.recipe.cookingpot.CookingPotRecipeGroup
import kc.nullblank.customcontent.recipe.cuttingboard.CuttingBoardRecipe
import kc.nullblank.customcontent.recipe.cuttingboard.CuttingBoardRecipeDeserializer
import kc.nullblank.customcontent.recipe.cuttingboard.CuttingBoardRecipeGroup
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.world.item.recipe.RecipeManager

@Init(stage = InitStage.POST_WORLD, runBefore = [RecipeManager::class])
object RecipeTypes {
    val COOKING_POT = registerRecipeType("cooking_pot", CookingPotRecipe::class, CookingPotRecipeGroup, CookingPotRecipeDeserializer)
    val CUTTING_BOARD = registerRecipeType("cutting_board", CuttingBoardRecipe::class, CuttingBoardRecipeGroup, CuttingBoardRecipeDeserializer)
}
