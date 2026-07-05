package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.registerRecipeType
import kc.nullblank.ubesdelight.recipe.bakingmat.BakingMatRecipe
import kc.nullblank.ubesdelight.recipe.bakingmat.BakingMatRecipeDeserializer
import kc.nullblank.ubesdelight.recipe.bakingmat.BakingMatRecipeGroup
import kc.nullblank.ubesdelight.recipe.cookingpot.CookingPotRecipe
import kc.nullblank.ubesdelight.recipe.cookingpot.CookingPotRecipeDeserializer
import kc.nullblank.ubesdelight.recipe.cookingpot.CookingPotRecipeGroup
import kc.nullblank.ubesdelight.recipe.cuttingboard.CuttingBoardRecipe
import kc.nullblank.ubesdelight.recipe.cuttingboard.CuttingBoardRecipeDeserializer
import kc.nullblank.ubesdelight.recipe.cuttingboard.CuttingBoardRecipeGroup
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage

@Init(stage = InitStage.POST_WORLD)
object RecipeTypes {
    val COOKING_POT = registerRecipeType("cooking_pot", CookingPotRecipe::class, CookingPotRecipeGroup, CookingPotRecipeDeserializer)
    val CUTTING_BOARD = registerRecipeType("cutting_board", CuttingBoardRecipe::class, CuttingBoardRecipeGroup, CuttingBoardRecipeDeserializer)
    val BAKING_MAT = registerRecipeType("baking_mat", BakingMatRecipe::class, BakingMatRecipeGroup, BakingMatRecipeDeserializer)
}
