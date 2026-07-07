package kc.nullblank.ubesdelight.listener

import kc.nullblank.ubesdelight.registry.Items
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerItemConsumeEvent
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.util.item.novaItem
import xyz.xenondevs.nova.util.registerEvents

@Init(stage = InitStage.POST_WORLD)
object DrinkConsumeListener : Listener {

    init {
        this.registerEvents()
    }

    @EventHandler
    fun onDrinkConsume(event: PlayerItemConsumeEvent) {
        val novaItem = event.item.novaItem ?: return
        val player = event.player

        when (novaItem) {
            Items.CONDENSED_MILK_BOTTLE -> {
                val effects = player.activePotionEffects
                if (effects.isNotEmpty()) {
                    player.removePotionEffect(effects.random().type) // remove a random effect (positive or negative)
                }
            }
            Items.HOT_COCOA -> {
                val effects = player.activePotionEffects.filter { isNegativeEffect(it.type) }
                if (effects.isNotEmpty()) {
                    player.removePotionEffect(effects.random().type) // remove a random negative effect
                }
            }
            Items.APPLE_CIDER -> {
                player.addPotionEffect(PotionEffect(PotionEffectType.ABSORPTION, 1200, 0)) // give 2 hearts of absorption for 1 min
            }
            Items.MELON_JUICE -> {
                @Suppress("DEPRECATION")
                player.health = (player.health + 2.0).coerceAtMost(player.maxHealth) // heals 2 hearts
            }
        }
    }

        private fun isNegativeEffect(type: PotionEffectType): Boolean {
        return type == PotionEffectType.SLOWNESS || 
               type == PotionEffectType.MINING_FATIGUE ||
               type == PotionEffectType.INSTANT_DAMAGE || 
               type == PotionEffectType.NAUSEA ||
               type == PotionEffectType.BLINDNESS || 
               type == PotionEffectType.HUNGER ||
               type == PotionEffectType.WEAKNESS || 
               type == PotionEffectType.POISON ||
               type == PotionEffectType.WITHER || 
               type == PotionEffectType.BAD_OMEN || 
               type == PotionEffectType.DARKNESS ||
               type == PotionEffectType.LEVITATION ||
               type == PotionEffectType.UNLUCK ||
               type == PotionEffectType.OOZING ||
               type == PotionEffectType.WEAVING ||
               type == PotionEffectType.INFESTED ||
               type == PotionEffectType.TRIAL_OMEN ||
               type == PotionEffectType.RAID_OMEN
    }

}
