package kc.nullblank.ubesdelight.block.behavior

import kc.nullblank.ubesdelight.block.BlockStateProperties
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.entity.Entity
import org.bukkit.entity.LivingEntity
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.Damageable
import xyz.xenondevs.nova.context.Context
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions
import xyz.xenondevs.nova.context.intention.DefaultContextIntentions.BlockInteract
import xyz.xenondevs.nova.context.param.DefaultContextParamTypes
import xyz.xenondevs.nova.util.BlockUtils.updateBlockState
import xyz.xenondevs.nova.world.BlockPos
import xyz.xenondevs.nova.world.block.behavior.BlockBehavior
import xyz.xenondevs.nova.world.block.state.NovaBlockState
import kotlin.random.Random

object KalanBehavior : BlockBehavior {
    override fun handlePlace(pos: BlockPos, state: NovaBlockState, ctx: Context<DefaultContextIntentions.BlockPlace>) {
        updateBlockState(pos, state.with(BlockStateProperties.HEATED, true))
    }
    
    override fun handleInteract(pos: BlockPos, state: NovaBlockState, ctx: Context<BlockInteract>): Boolean {
        val player = ctx[DefaultContextParamTypes.SOURCE_PLAYER] ?: return false
        val hand = ctx[DefaultContextParamTypes.INTERACTION_HAND] ?: return false
        val heldStack = ctx[DefaultContextParamTypes.INTERACTION_ITEM_STACK] ?: ItemStack.empty()
        val lit = state[BlockStateProperties.HEATED] == true
        
        if (lit && heldStack.type.name.endsWith("_SHOVEL")) {
            extinguish(pos, state)
            damageHeldItem(player.gameMode, heldStack, hand, player.inventory)
            return true
        }
        
        if (lit && heldStack.type == Material.WATER_BUCKET) {
            extinguish(pos, state)
            if (player.gameMode != GameMode.CREATIVE) {
                setHeldItem(hand, player.inventory, ItemStack(Material.BUCKET))
            }
            return true
        }
        
        if (!lit && heldStack.type == Material.FLINT_AND_STEEL) {
            ignite(pos, state)
            damageHeldItem(player.gameMode, heldStack, hand, player.inventory)
            return true
        }
        
        if (!lit && heldStack.type == Material.FIRE_CHARGE) {
            ignite(pos, state)
            if (player.gameMode != GameMode.CREATIVE) {
                heldStack.subtract()
            }
            return true
        }
        
        return false
    }
    
    override fun handleEntityInside(pos: BlockPos, state: NovaBlockState, entity: Entity) {
        if (state[BlockStateProperties.HEATED] == true && entity is LivingEntity) {
            entity.damage(1.0)
        }
    }
    
    override fun handleRandomTick(pos: BlockPos, state: NovaBlockState) {
        if (state[BlockStateProperties.HEATED] != true) return
        if (Random.nextInt(5) == 0) {
            val location = pos.location.add(0.5, 0.45, 0.5)
            pos.world.spawnParticle(Particle.SMOKE, location, 1, 0.25, 0.1, 0.25, 0.01)
            pos.world.spawnParticle(Particle.FLAME, location, 1, 0.2, 0.05, 0.2, 0.01)
        }
        if (Random.nextInt(10) == 0) {
            pos.world.playSound(pos.location, Sound.BLOCK_CAMPFIRE_CRACKLE, SoundCategory.BLOCKS, 0.6f, 1.0f)
        }
    }
    
    override fun ticksRandomly(state: NovaBlockState): Boolean {
        return state[BlockStateProperties.HEATED] == true
    }
    
    private fun ignite(pos: BlockPos, state: NovaBlockState) {
        updateBlockState(pos, state.with(BlockStateProperties.HEATED, true))
        pos.world.playSound(pos.location, Sound.ITEM_FLINTANDSTEEL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f)
    }
    
    private fun extinguish(pos: BlockPos, state: NovaBlockState) {
        updateBlockState(pos, state.with(BlockStateProperties.HEATED, false))
        pos.world.playSound(pos.location, Sound.ENTITY_GENERIC_EXTINGUISH_FIRE, SoundCategory.BLOCKS, 1.0f, 1.0f)
    }
    
    private fun damageHeldItem(gameMode: GameMode, heldStack: ItemStack, hand: EquipmentSlot, inventory: org.bukkit.inventory.PlayerInventory) {
        if (gameMode == GameMode.CREATIVE) return
        val meta = heldStack.itemMeta
        if (meta is Damageable) {
            meta.damage += 1
            heldStack.itemMeta = meta
            if (meta.damage >= heldStack.type.maxDurability) {
                setHeldItem(hand, inventory, ItemStack.empty())
            }
        } else {
            heldStack.subtract()
        }
    }
    
    private fun setHeldItem(hand: EquipmentSlot, inventory: org.bukkit.inventory.PlayerInventory, itemStack: ItemStack) {
        when (hand) {
            EquipmentSlot.HAND -> inventory.setItemInMainHand(itemStack)
            EquipmentSlot.OFF_HAND -> inventory.setItemInOffHand(itemStack)
            else -> {}
        }
    }
}
