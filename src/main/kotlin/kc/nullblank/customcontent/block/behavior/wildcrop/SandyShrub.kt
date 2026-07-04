package kc.nullblank.farmersdelight.block.behavior.wildcrop

import kc.nullblank.farmersdelight.block.behavior.WildcropBlock
import org.bukkit.inventory.ItemStack

class SandyShrub : WildcropBlock() {
    override val canDropSeed: Boolean
        get() = false
    override fun seedItem(): ItemStack? {
        return null
    }
}