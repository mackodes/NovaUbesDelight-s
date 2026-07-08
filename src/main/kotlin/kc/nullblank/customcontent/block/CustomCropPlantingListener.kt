package kc.nullblank.customcontent.block

import kc.nullblank.customcontent.registry.Blocks
import kc.nullblank.customcontent.registry.Items
import org.bukkit.GameMode
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.util.BlockUtils
import xyz.xenondevs.nova.util.item.novaItem
import xyz.xenondevs.nova.util.novaBlock
import xyz.xenondevs.nova.util.registerEvents
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.pos

@Init(stage = InitStage.POST_WORLD)
object CustomCropPlantingListener : Listener {

    init {
        registerEvents()
    }

    @EventHandler
    fun onPlantCrop(event: PlayerInteractEvent) {
        if (event.action != Action.RIGHT_CLICK_BLOCK || event.hand != EquipmentSlot.HAND || event.blockFace != BlockFace.UP) {
            return
        }

        val farmland = event.clickedBlock ?: return
        val item = event.item ?: return
        val cropState = cropStateFor(farmland, item.novaItem) ?: return

        val above = farmland.getRelative(BlockFace.UP)
        if (!above.isEmpty) return

        val context = Context.intention(DefaultContextIntentions.BlockPlace)
            .param(DefaultContextParamTypes.BLOCK_POS, above.pos)
            .param(DefaultContextParamTypes.BLOCK_STATE_NOVA, cropState)
            .param(DefaultContextParamTypes.SOURCE_PLAYER, event.player)
            .param(DefaultContextParamTypes.SOURCE_ENTITY, event.player)
            .param(DefaultContextParamTypes.BLOCK_PLACE_EFFECTS, true)
            .build()

        event.isCancelled = true
        if (BlockUtils.placeBlock(context) && event.player.gameMode != GameMode.CREATIVE) {
            item.subtract()
        }
    }

    private fun cropStateFor(farmland: Block, item: Any?): NovaBlockState? {
        return when (item) {
            Items.RICE -> if (farmland.novaBlock == Blocks.MUDDY_FARMLAND) riceState() else null
            Items.CABBAGE_SEEDS -> if (farmland.novaBlock == Blocks.RICH_SOIL_FARMLAND) cabbageState() else null
            Items.TOMATO_SEEDS -> if (farmland.novaBlock == Blocks.RICH_SOIL_FARMLAND) tomatoState() else null
            Items.ONION -> if (farmland.novaBlock == Blocks.RICH_SOIL_FARMLAND) onionState() else null
            else -> null
        }
    }

    private fun riceState(): NovaBlockState =
        cropState(Blocks.RICE_CROP.defaultBlockState, maxAge = 7, buddingAge = 3)

    private fun cabbageState(): NovaBlockState =
        cropState(Blocks.CABBAGES_CROP.defaultBlockState, maxAge = 7, buddingAge = -1)

    private fun tomatoState(): NovaBlockState =
        cropState(Blocks.TOMATOES_CROP.defaultBlockState, maxAge = 7, buddingAge = 3)

    private fun onionState(): NovaBlockState =
        cropState(Blocks.ONION_CROP.defaultBlockState, maxAge = 3, buddingAge = -1)

    private fun cropState(state: NovaBlockState, maxAge: Int, buddingAge: Int): NovaBlockState {
        return state.with(BlockStateProperties.MAX_AGE, maxAge)
            .with(BlockStateProperties.BUDDING_AGE, buddingAge)
    }
}
