package kc.nullblank.customcontent.tileentity

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import kc.nullblank.customcontent.registry.Items
import kc.nullblank.customcontent.registry.Sounds
import kc.nullblank.customcontent.registry.Tags
import kc.nullblank.customcontent.util.isTag
import kc.nullblank.customcontent.util.safeGive
import net.kyori.adventure.text.Component
import org.bukkit.GameMode
import org.bukkit.Location
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.SoundCategory
import org.bukkit.block.data.Lightable
import org.bukkit.entity.ItemDisplay
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.util.Vector
import org.joml.Matrix4f
import kotlin.math.ceil
import kotlin.math.min
import xyz.xenondevs.cbf.Compound
import xyz.xenondevs.invui.inventory.get
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.center
import xyz.xenondevs.nova.util.item.novaItem
import xyz.xenondevs.nova.util.novaBlock
import xyz.xenondevs.nova.util.novaBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.block.tileentity.TileEntity
import kotlin.random.Random

class Skillet(
    pos: BlockPos,
    state: NovaBlockState,
    data: Compound
) : TileEntity(pos, state, data) {
    private val inventory = storedInventory("item", 1)
    private var cookTime: Int by storedValue("cookTime", true) { 0 }

    override fun handleEnable() {
        syncDisplay()
    }

    override fun handleRightClick(ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: ctx[DefaultContextParamTypes.SOURCE_ENTITY] as? Player
        val clickItem = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: ItemStack.empty()
        val storedItem = getStoredItem()

        if (!storedItem.isEmpty) {
            if (clickItem.isEmpty) {
                retrieveItem(player)
                return true
            }
            if (storedItem.isSimilar(clickItem) && storedItem.amount < min(storedItem.maxStackSize, inventory.getMaxSlotStackSize(0))) {
                addItems(clickItem, player)
                return true
            }
            return false
        }

        if (clickItem.isEmpty) {
            return false
        }

        placeItem(clickItem.clone(), player)
        if (player != null && player.gameMode != GameMode.CREATIVE) {
            clickItem.amount = 0
        }
        return true
    }

    override fun handleBreak(ctx: Context<DefaultContextIntentions.BlockBreak>) {
        retrieveItem()
        removeDisplay()
        super.handleBreak(ctx)
    }

    override fun handleTick() {
        val input = getStoredItem()
        val recipe = getSkilletRecipe(input)
        if (input.isEmpty || recipe == null || !isHeated()) {
            cookTime = 0
            return
        }

        cookTime += TICK_INTERVAL
        animateTick()

        if (cookTime >= recipe.time) {
            finishCooking(recipe.result)
        }
    }

    private fun placeItem(item: ItemStack, player: Player?) {
        item.amount = item.amount.coerceAtMost(min(item.maxStackSize, inventory.getMaxSlotStackSize(0)))
        inventory.setItem(SELF_UPDATE_REASON, 0, item)
        cookTime = 0
        syncDisplay()
        pos.world.playSound(displayLocation(), Sounds.BLOCK_SKILLET_ADD_FOOD, SoundCategory.BLOCKS, 0.8f, Random.nextFloat() * 0.2f + 0.9f)

        if (getSkilletRecipe(item) == null) {
            player?.sendMessage(Component.translatable("nullb-farmersdelight.block.skillet.invalid_item"))
        }
    }

    private fun addItems(item: ItemStack, player: Player?) {
        val storedItem = getStoredItem()
        val maxAmount = min(storedItem.maxStackSize, inventory.getMaxSlotStackSize(0))
        val amountToAdd = (maxAmount - storedItem.amount).coerceAtMost(item.amount)
        if (amountToAdd <= 0) return

        val updatedItem = storedItem.clone()
        updatedItem.amount += amountToAdd
        inventory.setItem(SELF_UPDATE_REASON, 0, updatedItem)
        syncDisplay()
        pos.world.playSound(displayLocation(), Sounds.BLOCK_SKILLET_ADD_FOOD, SoundCategory.BLOCKS, 0.7f, Random.nextFloat() * 0.2f + 0.9f)

        if (player != null && player.gameMode != GameMode.CREATIVE) {
            item.amount -= amountToAdd
        }
    }

    private fun retrieveItem(player: Player? = null) {
        val item = getStoredItem()
        if (item.isEmpty) return

        inventory.setItem(SELF_UPDATE_REASON, 0, ItemStack.empty())
        cookTime = 0
        removeDisplay()

        if (player != null) {
            player.safeGive(item)
        } else {
            pos.world.dropItem(displayLocation(), item)
        }
    }

    private fun finishCooking(result: ItemStack) {
        cookTime = 0
        consumeInput()

        val drop = pos.world.dropItem(displayLocation(), result.clone())
        drop.velocity = Vector(0.0, 0.22, 0.0)
        pos.world.playSound(displayLocation(), Sounds.BLOCK_SKILLET_SIZZLE, SoundCategory.BLOCKS, 0.9f, Random.nextFloat() * 0.2f + 0.9f)
        pos.world.spawnParticle(Particle.SMOKE, displayLocation().add(0.0, 0.1, 0.0), 4, 0.12, 0.03, 0.12, 0.01)
    }

    private fun animateTick() {
        if (Random.nextFloat() < 0.35f) {
            pos.world.spawnParticle(Particle.SMOKE, displayLocation().add(0.0, 0.08, 0.0), 1, 0.12, 0.02, 0.12, 0.01)
        }
        if (Random.nextFloat() < 0.25f) {
            pos.world.playSound(displayLocation(), Sounds.BLOCK_SKILLET_SIZZLE, SoundCategory.BLOCKS, 0.35f, Random.nextFloat() * 0.2f + 0.9f)
        }
    }

    private fun getStoredItem(): ItemStack {
        return inventory[0] ?: ItemStack.empty()
    }

    private fun consumeInput() {
        val input = getStoredItem()
        if (input.isEmpty) {
            removeDisplays()
            return
        }

        if (input.amount <= 1) {
            inventory.setItem(SELF_UPDATE_REASON, 0, ItemStack.empty())
        } else {
            val remaining = input.clone()
            remaining.amount -= 1
            inventory.setItem(SELF_UPDATE_REASON, 0, remaining)
        }
        syncDisplay()
    }

    private fun isHeated(): Boolean {
        val blockBelow = pos.below.block
        if (blockBelow.novaBlock == Blocks.STOVE) {
            return blockBelow.novaBlockState?.get(BlockStateProperties.LIT) == true
        }
        if (!blockBelow.isTag(Tags.HEAT_SOURCE) && !blockBelow.isTag(Tags.TRAY_HEAT_SOURCE)) {
            return false
        }
        if (blockBelow.type == Material.SMOKER) {
            return true
        }

        val blockData = blockBelow.blockData
        return blockData !is Lightable || blockData.isLit
    }

    private fun syncDisplay() {
        val item = getStoredItem()
        if (item.isEmpty) {
            removeDisplays()
            return
        }

        removeDisplays()
        repeat(getDisplayLayerCount(item.amount)) { layer ->
            pos.world.spawn(displayLocation(layer), ItemDisplay::class.java) { display ->
                display.addScoreboardTag(DISPLAY_TAG)
                display.isPersistent = true
                display.setItemStack(item.asOne())
                display.itemDisplayTransform = ItemDisplay.ItemDisplayTransform.FIXED
                display.setTransformationMatrix(displayTransform(layer))
            }
        }
    }

    private fun removeDisplay() {
        removeDisplays()
    }

    private fun removeDisplays() {
        findDisplays().forEach(ItemDisplay::remove)
    }

    private fun findDisplays(): List<ItemDisplay> {
        return pos.world.getNearbyEntities(displayLocation(), 0.35, 0.35, 0.35)
            .filter { DISPLAY_TAG in it.scoreboardTags }
            .filterIsInstance<ItemDisplay>()
    }

    private fun displayLocation(layer: Int = 0): Location {
        return pos.location.center().add(0.0, 0.08 + layer * 0.015, 0.0)
    }

    private fun displayTransform(layer: Int): Matrix4f {
        val xOffset = when (layer) {
            1 -> 0.53f
            2 -> 0.47f
            3 -> 0.52f
            else -> 0.5f
        }
        val zOffset = when (layer) {
            1 -> 0.48f
            2 -> 0.52f
            3 -> 0.54f
            else -> 0.5f
        }
        return Matrix4f(0.45f, 0f, 0f, xOffset, 0f, 0f, -0.45f, 0.82f, 0f, 0.45f, 0f, zOffset, 0f, 0f, 0f, 1f)
            .rotateLocalY(Math.toRadians((layer * 12).toDouble()).toFloat())
    }

    private fun getDisplayLayerCount(amount: Int): Int {
        if (amount <= 1) return 1
        return ceil(amount / 16.0).toInt().coerceIn(2, 4)
    }

    private fun getSkilletRecipe(input: ItemStack): SkilletRecipe? {
        if (input.isEmpty) return null
        return RECIPES.firstOrNull { it.matches(input) }
    }

    private data class SkilletRecipe(
        val time: Int,
        val result: ItemStack,
        val matches: (ItemStack) -> Boolean
    )

    companion object {
        private const val DISPLAY_TAG = "farmersdelight:skillet"
        const val TICK_INTERVAL = 10

        private val RECIPES: List<SkilletRecipe>
            get() = listOf(
                SkilletRecipe(200, Items.FRIED_EGG.createItemStack()) { it.type == Material.EGG },
                SkilletRecipe(200, Items.COOKED_BACON.createItemStack()) { it.novaItem == Items.BACON },
                SkilletRecipe(200, Items.COOKED_CHICKEN_CUTS.createItemStack()) { it.novaItem == Items.CHICKEN_CUTS },
                SkilletRecipe(200, Items.COOKED_COD_SLICE.createItemStack()) { it.novaItem == Items.COD_SLICE },
                SkilletRecipe(200, Items.COOKED_SALMON_SLICE.createItemStack()) { it.novaItem == Items.SALMON_SLICE },
                SkilletRecipe(200, Items.COOKED_MUTTON_CHOPS.createItemStack()) { it.novaItem == Items.MUTTON_CHOPS },
                SkilletRecipe(200, Items.BEEF_PATTY.createItemStack()) { it.novaItem == Items.MINCED_BEEF }
            )
    }
}
