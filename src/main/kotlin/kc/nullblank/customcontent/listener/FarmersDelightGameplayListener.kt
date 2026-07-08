package kc.nullblank.customcontent.listener

import kc.nullblank.customcontent.registry.Items
import kc.nullblank.customcontent.registry.Sounds
import org.bukkit.GameMode
import org.bukkit.Material
import org.bukkit.Particle
import org.bukkit.Sound
import org.bukkit.SoundCategory
import org.bukkit.entity.AbstractHorse
import org.bukkit.entity.Damageable
import org.bukkit.entity.LivingEntity
import org.bukkit.entity.Player
import org.bukkit.entity.Snowball
import org.bukkit.entity.Wolf
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.FoodLevelChangeEvent
import org.bukkit.event.entity.ProjectileHitEvent
import org.bukkit.event.player.PlayerInteractEntityEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerItemConsumeEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.util.addToInventoryOrDrop
import xyz.xenondevs.nova.util.item.novaItem
import xyz.xenondevs.nova.util.registerEvents
import xyz.xenondevs.nova.util.runTask
import java.util.UUID
import kotlin.math.min
import kotlin.random.Random

@Init(stage = InitStage.POST_WORLD)
object FarmersDelightGameplayListener : Listener {
    private const val SHORT_NOURISHMENT_TICKS = 1200
    private const val MEDIUM_NOURISHMENT_TICKS = 3600
    private const val LONG_NOURISHMENT_TICKS = 6000
    private const val ROTTEN_TOMATO_TAG = "nullb_fd_rotten_tomato"

    private val nourishedUntil = mutableMapOf<UUID, Long>()

    init {
        this.registerEvents()
    }

    @EventHandler(ignoreCancelled = true)
    fun onConsume(event: PlayerItemConsumeEvent) {
        val item = event.item
        val novaItem = item.novaItem
        val player = event.player

        runTask {
            when (novaItem) {
                Items.MILK_BOTTLE -> removeRandomCurableEffect(player)
                Items.HOT_COCOA -> removeRandomHarmfulEffect(player)
                Items.MELON_JUICE -> player.health = min(player.health + 2.0, player.maxHealth)
                Items.MELON_POPSICLE -> {
                    player.fireTicks = 0
                    player.freezeTicks = 0
                }
            }

            nourishmentDuration(item)?.let { durationTicks ->
                val until = System.currentTimeMillis() + durationTicks * 50L
                nourishedUntil[player.uniqueId] = maxOf(nourishedUntil[player.uniqueId] ?: 0L, until)
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onFoodLevelChange(event: FoodLevelChangeEvent) {
        val player = event.entity as? Player ?: return
        val until = nourishedUntil[player.uniqueId] ?: return

        if (System.currentTimeMillis() > until) {
            nourishedUntil.remove(player.uniqueId)
            return
        }

        if (event.foodLevel < player.foodLevel) {
            event.isCancelled = true
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onFeedAnimal(event: PlayerInteractEntityEvent) {
        val player = event.player
        val stack = player.inventory.getItem(event.hand)
        val target = event.rightClicked

        when (stack.novaItem) {
            Items.DOG_FOOD -> {
                val wolf = target as? Wolf ?: return
                if (!wolf.isTamed || wolf.isDead) return
                applyDogFood(player, event.hand, stack, wolf)
                event.isCancelled = true
            }

            Items.HORSE_FEED -> {
                val horse = target as? AbstractHorse ?: return
                if (!horse.isTamed || horse.isDead) return
                applyHorseFeed(player, event.hand, stack, horse)
                event.isCancelled = true
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onThrowRottenTomato(event: PlayerInteractEvent) {
        val player = event.player
        val stack = event.item ?: return
        if (stack.novaItem != Items.ROTTEN_TOMATO) return
        if (event.action != Action.RIGHT_CLICK_AIR && event.action != Action.RIGHT_CLICK_BLOCK) return

        event.isCancelled = true
        val projectile = player.launchProjectile(Snowball::class.java)
        val display = stack.clone()
        display.amount = 1
        projectile.item = display
        projectile.addScoreboardTag(ROTTEN_TOMATO_TAG)
        player.world.playSound(player.location, Sounds.ENTITY_ROTTEN_TOMATO_THROW, SoundCategory.PLAYERS, 0.5f, 0.8f)

        if (player.gameMode != GameMode.CREATIVE) {
            stack.subtract()
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onRottenTomatoHit(event: ProjectileHitEvent) {
        val projectile = event.entity
        if (!projectile.scoreboardTags.contains(ROTTEN_TOMATO_TAG)) return

        val location = projectile.location
        location.world.spawnParticle(Particle.ITEM, location, 12, 0.18, 0.18, 0.18, 0.02, Items.ROTTEN_TOMATO.createItemStack())
        location.world.playSound(location, Sounds.ENTITY_ROTTEN_TOMATO_HIT, SoundCategory.PLAYERS, 0.8f, 1.0f)
        event.hitEntity?.let { entity ->
            if (entity is LivingEntity) {
                entity.damage(0.0, projectile.shooter as? Player)
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    fun onSkilletAttack(event: EntityDamageByEntityEvent) {
        val player = event.damager as? Player ?: return
        if (player.inventory.itemInMainHand.novaItem != Items.SKILLET) return

        val sound = if (player.attackCooldown >= 0.9f) Sounds.ITEM_SKILLET_ATTACK_STRONG else Sounds.ITEM_SKILLET_ATTACK_WEAK
        player.world.playSound(player.location, sound, SoundCategory.PLAYERS, 0.75f, 1.0f)
    }

    private fun nourishmentDuration(item: ItemStack): Int? {
        return when (item.novaItem) {
            Items.BACON_AND_EGGS,
            Items.RATATOUILLE -> SHORT_NOURISHMENT_TICKS

            Items.BEEF_STEW,
            Items.VEGETABLE_SOUP,
            Items.FISH_STEW,
            Items.ONION_SOUP,
            Items.CHICKEN_SOUP,
            Items.FRIED_RICE,
            Items.STEAK_AND_POTATOES,
            Items.PASTA_WITH_MEATBALLS,
            Items.PASTA_WITH_MUTTON_CHOP,
            Items.MUSHROOM_RICE,
            Items.GRILLED_SALMON -> MEDIUM_NOURISHMENT_TICKS

            Items.PUMPKIN_SOUP,
            Items.BAKED_COD_STEW,
            Items.NOODLE_SOUP,
            Items.ROASTED_MUTTON_CHOPS,
            Items.VEGETABLE_NOODLES,
            Items.SQUID_INK_PASTA,
            Items.ROAST_CHICKEN,
            Items.STUFFED_PUMPKIN,
            Items.HONEY_GLAZED_HAM,
            Items.SHEPHERDS_PIE,
            Items.GLEAMING_SALAD -> LONG_NOURISHMENT_TICKS

            else -> when (item.type) {
                Material.MUSHROOM_STEW,
                Material.BEETROOT_SOUP -> MEDIUM_NOURISHMENT_TICKS
                Material.RABBIT_STEW -> LONG_NOURISHMENT_TICKS
                else -> null
            }
        }
    }

    private fun removeRandomCurableEffect(player: Player) {
        val effects = player.activePotionEffects.map { it.type }
        if (effects.isEmpty()) return
        player.removePotionEffect(effects.random())
    }

    private fun removeRandomHarmfulEffect(player: Player) {
        val harmfulEffects = setOfNotNull(
            PotionEffectType.getByName("BLINDNESS"),
            PotionEffectType.getByName("DARKNESS"),
            PotionEffectType.getByName("HUNGER"),
            PotionEffectType.getByName("MINING_FATIGUE"),
            PotionEffectType.getByName("NAUSEA"),
            PotionEffectType.getByName("POISON"),
            PotionEffectType.getByName("SLOWNESS"),
            PotionEffectType.getByName("WEAKNESS"),
            PotionEffectType.getByName("WITHER")
        )
        val active = player.activePotionEffects.map { it.type }.filter { it in harmfulEffects }
        if (active.isEmpty()) return
        player.removePotionEffect(active.random())
    }

    private fun applyDogFood(player: Player, hand: EquipmentSlot, stack: ItemStack, wolf: Wolf) {
        healFully(wolf)
        listOfNotNull(
            potion("SPEED", 6000, 0),
            potion("STRENGTH", 6000, 0),
            potion("DAMAGE_RESISTANCE", 6000, 0) ?: potion("RESISTANCE", 6000, 0)
        ).forEach(wolf::addPotionEffect)
        finishFeeding(player, hand, stack, Material.BOWL)
        wolf.world.playSound(wolf.location, Sound.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS, 0.8f, 0.8f)
        showFeedParticles(wolf)
    }

    private fun applyHorseFeed(player: Player, hand: EquipmentSlot, stack: ItemStack, horse: AbstractHorse) {
        healFully(horse)
        listOfNotNull(
            potion("SPEED", 6000, 1),
            potion("JUMP_BOOST", 6000, 0) ?: potion("JUMP", 6000, 0)
        ).forEach(horse::addPotionEffect)
        finishFeeding(player, hand, stack)
        horse.world.playSound(horse.location, Sound.ENTITY_HORSE_EAT, SoundCategory.PLAYERS, 0.8f, 0.8f)
        showFeedParticles(horse)
    }

    private fun finishFeeding(player: Player, hand: EquipmentSlot, stack: ItemStack, remainder: Material? = null) {
        if (player.gameMode == GameMode.CREATIVE) return

        stack.subtract()
        if (stack.amount <= 0) {
            player.inventory.setItem(hand, ItemStack.empty())
        }

        if (remainder != null) {
            player.addToInventoryOrDrop(ItemStack(remainder))
        }
    }

    private fun healFully(entity: Damageable) {
        entity.health = entity.maxHealth
    }

    private fun potion(name: String, duration: Int, amplifier: Int): PotionEffect? {
        val type = PotionEffectType.getByName(name) ?: return null
        return PotionEffect(type, duration, amplifier, false, true, true)
    }

    private fun showFeedParticles(entity: LivingEntity) {
        repeat(5) {
            entity.world.spawnParticle(
                Particle.HAPPY_VILLAGER,
                entity.location.add(Random.nextDouble(-0.4, 0.4), Random.nextDouble(0.4, 1.1), Random.nextDouble(-0.4, 0.4)),
                1,
                0.02,
                0.02,
                0.02,
                0.02
            )
        }
    }
}
