package kc.nullblank.customcontent.tileentity

import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.registry.Blocks
import kc.nullblank.customcontent.registry.Sounds
import net.kyori.adventure.text.Component
import org.bukkit.SoundCategory
import org.bukkit.block.BlockFace
import org.bukkit.entity.Player
import xyz.xenondevs.cbf.Compound
import xyz.xenondevs.invui.gui.Gui
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties
import xyz.xenondevs.nova.world.block.tileentity.TileEntity
import xyz.xenondevs.nova.world.block.tileentity.menu.TileEntityMenuClass
import xyz.xenondevs.nova.world.format.WorldDataManager
import kotlin.random.Random

class Cabinet(
    pos: BlockPos,
    state: NovaBlockState,
    data: Compound
) : TileEntity(pos, state, data) {
    private val inventory = storedInventory("inventory", SIZE)
    private var openViewers = 0
    private val hasOpenState: Boolean
        get() = block != Blocks.WOODEN_BASKET && block != Blocks.BAMBOO_BASKET

    override fun handleEnable() {
        openViewers = 0
        if (hasOpenState && blockState[BlockStateProperties.OPEN] == true) {
            setOpen(false, playSound = false)
        }
    }

    private fun openCabinet() {
        if (openViewers == 0) {
            setOpen(true)
        }
        openViewers++
    }

    private fun closeCabinet() {
        openViewers = (openViewers - 1).coerceAtLeast(0)
        if (openViewers == 0) {
            setOpen(false)
        }
    }

    private fun setOpen(open: Boolean, playSound: Boolean = true) {
        if (!hasOpenState) {
            return
        }
        if (!isEnabled || WorldDataManager.getBlockState(pos)?.block != block) {
            return
        }
        if (blockState[BlockStateProperties.OPEN] == open) {
            return
        }

        updateBlockState(blockState.with(BlockStateProperties.OPEN, open))
        if (playSound) {
            playSound(if (open) Sounds.BLOCK_CABINET_OPEN else Sounds.BLOCK_CABINET_CLOSE)
        }
    }

    private fun playSound(sound: String) {
        val facing = blockState[DefaultBlockStateProperties.FACING] ?: BlockFace.NORTH
        val location = pos.location.add(
            0.5 + facing.modX / 2.0,
            0.5 + facing.modY / 2.0,
            0.5 + facing.modZ / 2.0
        )
        pos.world.playSound(location, sound, SoundCategory.BLOCKS, 0.5f, Random.nextFloat() * 0.1f + 0.9f)
    }

    @TileEntityMenuClass
    private inner class CabinetMenu : GlobalTileEntityMenu() {
        override fun getTitle(): Component {
            val key = if (hasOpenState) {
                "nullb-farmersdelight.container.cabinet"
            } else {
                "nullb-farmersdelight.container.basket"
            }
            return Component.translatable(key)
        }

        override val gui = Gui.builder()
            .setStructure(
                "i i i i i i i i i",
                "i i i i i i i i i",
                "i i i i i i i i i"
            )
            .addIngredient('i', inventory)
            .build()

        override fun openWindow(player: Player) {
            val window = windowBuilder.build(player)
            menuContainer.registerWindow(window)
            window.addCloseHandler { _ -> closeCabinet() }

            openCabinet()
            try {
                window.open()
            } catch (throwable: Throwable) {
                closeCabinet()
                throw throwable
            }
        }
    }

    companion object {
        private const val SIZE = 27
    }
}
