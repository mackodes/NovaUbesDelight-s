package kc.nullblank.customcontent.block.behavior.wildcrop

import kc.nullblank.customcontent.block.behavior.WildcropBlock
import org.bukkit.inventory.ItemStack

class SandyShrub : WildcropBlock() {
    override val canDropSeed: Boolean
        get() = false
    override fun seedItem(): ItemStack? {
        return null
    }
}