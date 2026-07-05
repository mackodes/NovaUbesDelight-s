package kc.nullblank.ubesdelight.block.behavior.wildcrop

import kc.nullblank.ubesdelight.block.behavior.WildcropBlock
import org.bukkit.inventory.ItemStack

class SandyShrub : WildcropBlock() {
    override val canDropSeed: Boolean
        get() = false
    override fun seedItem(): ItemStack? {
        return null
    }
}