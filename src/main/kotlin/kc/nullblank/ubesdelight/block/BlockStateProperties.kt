package kc.nullblank.ubesdelight.block

import net.kyori.adventure.key.Key
import xyz.xenondevs.nova.world.block.state.property.impl.BooleanProperty
import xyz.xenondevs.nova.world.block.state.property.impl.EnumProperty
import xyz.xenondevs.nova.world.block.state.property.impl.IntProperty

object BlockStateProperties {
    val AGE = IntProperty(Key.key("ubesdelight","age"))
    val MAX_AGE = IntProperty(Key.key("ubesdelight", "max_age"))
    val BUDDING_AGE = IntProperty(Key.key("ubesdelight", "budding_age"))
    val HEATED = BooleanProperty(Key.key("ubesdelight", "heated"))
    val SUPPORT = EnumProperty<CookingPotSupport>(Key.key("ubesdelight", "support"))
    val PAIRED = BooleanProperty(Key.key("ubesdelight", "paired"))
    val BITES = IntProperty(Key.key("ubesdelight", "bites"))
    val SERVINGS = IntProperty(Key.key("ubesdelight", "servings"))
}

object ScopedBlockStateProperties {
    val AGE = BlockStateProperties.AGE.scope(0..7)
    val MAX_AGE = BlockStateProperties.MAX_AGE.scope(0..7)
    val BUDDING_AGE = BlockStateProperties.BUDDING_AGE.scope(-1..7)
    val HEATED = BlockStateProperties.HEATED.scope(false, true)
    val SUPPORT = BlockStateProperties.SUPPORT.scope(CookingPotSupport.NONE, CookingPotSupport.HANDLE, CookingPotSupport.TRAY)
    val PAIRED = BlockStateProperties.PAIRED.scope(false, true)
    val BITES = BlockStateProperties.BITES.scope(0..6)
    val SERVINGS = BlockStateProperties.SERVINGS.scope(0..8)
}
