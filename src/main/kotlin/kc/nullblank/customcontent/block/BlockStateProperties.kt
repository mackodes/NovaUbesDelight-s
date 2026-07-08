package kc.nullblank.customcontent.block

import net.kyori.adventure.key.Key
import xyz.xenondevs.nova.world.block.state.property.impl.BooleanProperty
import xyz.xenondevs.nova.world.block.state.property.impl.EnumProperty
import xyz.xenondevs.nova.world.block.state.property.impl.IntProperty

object BlockStateProperties {
    val AGE = IntProperty(Key.key("nullb-farmersdelight","age"))
    val MAX_AGE = IntProperty(Key.key("nullb-farmersdelight", "max_age"))
    val BUDDING_AGE = IntProperty(Key.key("nullb-farmersdelight", "budding_age"))
    val HEATED = BooleanProperty(Key.key("nullb-farmersdelight", "heated"))
    val SUPPORT = EnumProperty<CookingPotSupport>(Key.key("nullb-farmersdelight", "support"))
    val PAIRED = BooleanProperty(Key.key("nullb-farmersdelight", "paired"))
    val BITES = IntProperty(Key.key("nullb-farmersdelight", "bites"))
    val SERVINGS = IntProperty(Key.key("nullb-farmersdelight", "servings"))
    val COMPOSTING = IntProperty(Key.key("nullb-farmersdelight", "composting"))
    val LIT = BooleanProperty(Key.key("nullb-farmersdelight", "lit"))
    val OPEN = BooleanProperty(Key.key("nullb-farmersdelight", "open"))
}

object ScopedBlockStateProperties {
    val AGE = BlockStateProperties.AGE.scope(0..7)
    val MAX_AGE = BlockStateProperties.MAX_AGE.scope(0..7)
    val BUDDING_AGE = BlockStateProperties.BUDDING_AGE.scope(-1..7)
    val HEATED = BlockStateProperties.HEATED.scope(false, true)
    val SUPPORT = BlockStateProperties.SUPPORT.scope(CookingPotSupport.NONE, CookingPotSupport.HANDLE, CookingPotSupport.TRAY)
    val PAIRED = BlockStateProperties.PAIRED.scope(false, true)
    val BITES = BlockStateProperties.BITES.scope(0..3)
    val SERVINGS = BlockStateProperties.SERVINGS.scope(0..8)
    val COMPOSTING = BlockStateProperties.COMPOSTING.scope(0..7)
    val LIT = BlockStateProperties.LIT.scope(false, true)
    val OPEN = BlockStateProperties.OPEN.scope(false, true)
}
