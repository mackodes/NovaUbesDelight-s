package kc.nullblank.ubesdelight.recipe.bakingmat

import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import kc.nullblank.ubesdelight.recipe.cuttingboard.ChanceResult
import org.bukkit.inventory.RecipeChoice
import xyz.xenondevs.commons.gson.getFloatOrNull
import xyz.xenondevs.commons.gson.getIntOrNull
import xyz.xenondevs.commons.gson.getStringOrNull
import xyz.xenondevs.nova.serialization.json.serializer.RecipeDeserializer
import xyz.xenondevs.nova.serialization.json.serializer.RecipeDeserializer.Companion.getRecipeKey
import xyz.xenondevs.nova.util.item.ItemUtils
import xyz.xenondevs.nova.util.item.ItemUtils.getItemStack
import java.io.File

object BakingMatRecipeDeserializer : RecipeDeserializer<BakingMatRecipe> {
    override fun deserialize(json: JsonObject, file: File): BakingMatRecipe {
        val inputs = parseChoices(json.getAsJsonArray("ingredients"))
        val processingStages = parseChoices(json.getAsJsonArray("processing_stages") ?: JsonArray())
        val results = parseResults(json.getAsJsonArray("result"))
        val soundId = json.getStringOrNull("sound") ?: ""

        return BakingMatRecipe(getRecipeKey(file), inputs, processingStages, results, soundId)
    }

    private fun parseChoices(array: JsonArray): List<RecipeChoice> =
        array.map { element ->
            element as JsonObject
            when {
                element.has("item") -> ItemUtils.getRecipeChoice(listOf(element.getStringOrNull("item") ?: ""))
                element.has("items") -> ItemUtils.getRecipeChoice(element.getAsJsonArray("items").map { it.asString })
                else -> throw IllegalArgumentException("Baking mat ingredient is missing item/items: $element")
            }
        }

    private fun parseResults(array: JsonArray): List<ChanceResult> =
        array.map { parseResult(it) }

    private fun parseResult(element: JsonElement): ChanceResult {
        element as JsonObject
        val item = getItemStack(element.getStringOrNull("item") ?: element.getStringOrNull("items") ?: "")
        val amount = element.getIntOrNull("count") ?: element.getIntOrNull("amount") ?: 1
        val chance = element.getFloatOrNull("chance") ?: element.getFloatOrNull("chances") ?: 1f
        return ChanceResult(item.asQuantity(amount), chance)
    }
}
