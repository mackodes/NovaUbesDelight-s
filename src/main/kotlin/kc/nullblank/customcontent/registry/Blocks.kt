package kc.nullblank.customcontent.registry

import kc.nullblank.customcontent.KCCustomNovaAddon.block
import kc.nullblank.customcontent.KCCustomNovaAddon.tileEntity
import kc.nullblank.customcontent.block.BlockStateProperties
import kc.nullblank.customcontent.block.CookingPotSupport
import kc.nullblank.customcontent.block.ScopedBlockStateProperties
import kc.nullblank.customcontent.block.ScopedBlockStateProperties.PAIRED
import kc.nullblank.customcontent.block.behavior.Ageable
import kc.nullblank.customcontent.block.behavior.CabinetBlock
import kc.nullblank.customcontent.block.behavior.CookingPotBehavior
import kc.nullblank.customcontent.block.behavior.CuttingBoard
import kc.nullblank.customcontent.block.behavior.MushroomColony
import kc.nullblank.customcontent.block.behavior.MuddyFarmland
import kc.nullblank.customcontent.block.behavior.OrganicCompost
import kc.nullblank.customcontent.block.behavior.PairedBlock
import kc.nullblank.customcontent.block.behavior.RichSoil
import kc.nullblank.customcontent.block.behavior.RichSoilFarmland
import kc.nullblank.customcontent.block.behavior.SkilletBlock
import kc.nullblank.customcontent.block.behavior.StoveBlock
import kc.nullblank.customcontent.block.behavior.TatamiMatFoot
import kc.nullblank.customcontent.block.behavior.TatamiMatHead
import kc.nullblank.customcontent.block.behavior.feastblock.GleamingSaladBlock
import kc.nullblank.customcontent.block.behavior.crop.CabbageCrop
import kc.nullblank.customcontent.block.behavior.crop.OnionCrop
import kc.nullblank.customcontent.block.behavior.crop.RiceCrop
import kc.nullblank.customcontent.block.behavior.crop.TomatoCrop
import kc.nullblank.customcontent.block.behavior.feastblock.HoneyGlazedHamBlock
import kc.nullblank.customcontent.block.behavior.feastblock.RiceRollMedleyBlock
import kc.nullblank.customcontent.block.behavior.feastblock.RoastChickenBlock
import kc.nullblank.customcontent.block.behavior.feastblock.ShepherdsPieBlock
import kc.nullblank.customcontent.block.behavior.feastblock.StuffedPumpkinBlock
import kc.nullblank.customcontent.block.behavior.pie.ApplePie
import kc.nullblank.customcontent.block.behavior.pie.ChocolatePie
import kc.nullblank.customcontent.block.behavior.pie.SweetBerryCheesecake
import kc.nullblank.customcontent.block.behavior.wildcrop.SandyShrub
import kc.nullblank.customcontent.block.behavior.wildcrop.WildBeetroots
import kc.nullblank.customcontent.block.behavior.wildcrop.WildCabbages
import kc.nullblank.customcontent.block.behavior.wildcrop.WildCarrots
import kc.nullblank.customcontent.block.behavior.wildcrop.WildOnions
import kc.nullblank.customcontent.block.behavior.wildcrop.WildPotatoes
import kc.nullblank.customcontent.block.behavior.wildcrop.WildRice
import kc.nullblank.customcontent.block.behavior.wildcrop.WildTomatoes
import kc.nullblank.customcontent.tileentity.Cabinet
import kc.nullblank.customcontent.tileentity.CookingPot
import kc.nullblank.customcontent.tileentity.Skillet
import org.bukkit.Material
import org.bukkit.block.BlockFace
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.resources.builder.layout.block.BackingStateCategory
import xyz.xenondevs.nova.world.block.NovaBlock
import xyz.xenondevs.nova.world.block.NovaBlockBuilder
import xyz.xenondevs.nova.world.block.behavior.BlockBehaviorHolder
import xyz.xenondevs.nova.world.block.behavior.BlockDrops
import xyz.xenondevs.nova.world.block.behavior.BlockSounds
import xyz.xenondevs.nova.world.block.behavior.Breakable
import xyz.xenondevs.nova.world.block.behavior.TileEntityDrops
import xyz.xenondevs.nova.world.block.behavior.TileEntityInteractive
import xyz.xenondevs.nova.world.block.behavior.TileEntityLimited
import xyz.xenondevs.nova.world.block.sound.SoundGroup
import xyz.xenondevs.nova.world.block.state.property.DefaultBlockStateProperties
import xyz.xenondevs.nova.world.block.state.property.DefaultScopedBlockStateProperties.AXIS
import xyz.xenondevs.nova.world.block.state.property.DefaultScopedBlockStateProperties.FACING_CARTESIAN
import xyz.xenondevs.nova.world.block.state.property.DefaultScopedBlockStateProperties.FACING_HORIZONTAL
import xyz.xenondevs.nova.world.item.tool.VanillaToolCategories
import xyz.xenondevs.nova.world.item.tool.VanillaToolTiers

@Init(stage = InitStage.PRE_PACK)
object Blocks {
    private val CROP = Breakable(0.0, setOf(VanillaToolCategories.AXE), VanillaToolTiers.WOOD, false, Material.TALL_GRASS)
    private val MUD = Breakable(0.5, setOf(VanillaToolCategories.SHOVEL), VanillaToolTiers.WOOD, false, Material.MUD)
    private val BAG = Breakable(0.8, setOf(VanillaToolCategories.SHEARS), VanillaToolTiers.WOOD, false, Material.WHITE_WOOL)
    private val BALE = Breakable(0.8, setOf(VanillaToolCategories.HOE), VanillaToolTiers.WOOD, false, Material.HAY_BLOCK)
    private val CRATE = Breakable(2.0, setOf(VanillaToolCategories.AXE), VanillaToolTiers.WOOD, false, Material.OAK_PLANKS)
    private val LIGHT_METAL = Breakable(0.5, setOf(VanillaToolCategories.PICKAXE), VanillaToolTiers.WOOD, false, Material.CAULDRON)
    private val SPRUCE_PLANK = Breakable(0.5, setOf(VanillaToolCategories.AXE), VanillaToolTiers.WOOD, false, Material.SPRUCE_PLANKS)
    private val IRON = Breakable(3.5, setOf(VanillaToolCategories.PICKAXE), VanillaToolTiers.WOOD, false, Material.IRON_BLOCK)
    private val SOIL = Breakable(0.5, setOf(VanillaToolCategories.SHOVEL), VanillaToolTiers.WOOD, false, Material.DIRT)
    private val SOFT_PLANT = Breakable(0.0, emptySet(), null, false, Material.BROWN_MUSHROOM)
    
    val COOKING_POT = tileEntity("cooking_pot", ::CookingPot) {
        behaviors(
            TileEntityLimited,
            TileEntityDrops,
            TileEntityInteractive,
            LIGHT_METAL,
            BlockSounds(SoundGroup.LANTERN),
            CookingPotBehavior
        )
        tickrate(20)
        stateProperties(FACING_HORIZONTAL, ScopedBlockStateProperties.SUPPORT, ScopedBlockStateProperties.HEATED)
        entityBacked {
            val support = getPropertyValueOrThrow(BlockStateProperties.SUPPORT)
            when (support) {
                CookingPotSupport.HANDLE -> getModel("block/cooking_pot_handle").rotated()
                CookingPotSupport.TRAY -> getModel("block/cooking_pot_tray").rotated()
                else -> getModel("block/cooking_pot").rotated()
            }
        }
    }
    val CUTTING_BOARD = block("cutting_board") {
        behaviors(
            SPRUCE_PLANK,
            BlockSounds(SoundGroup.WOOD),
            BlockDrops,
            CuttingBoard
        )
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED) { defaultModel.rotated() }
    }

    val STOVE = block("stove") {
        behaviors(IRON, BlockDrops, BlockSounds(SoundGroup.LANTERN), StoveBlock)
        stateProperties(FACING_HORIZONTAL, ScopedBlockStateProperties.LIT)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            if (getPropertyValueOrThrow(BlockStateProperties.LIT)) {
                getModel("block/stove_on").rotated()
            } else {
                getModel("block/stove").rotated()
            }
        }
    }

    val SKILLET = tileEntity("skillet", ::Skillet) {
        behaviors(TileEntityLimited, SkilletBlock, TileEntityDrops, TileEntityInteractive, LIGHT_METAL, BlockSounds(SoundGroup.LANTERN))
        tickrate(Skillet.TICK_INTERVAL)
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/skillet").rotated()
        }
    }
    
    val CARROT_CRATE = nonInteractiveBlock("carrot_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val POTATO_CRATE = nonInteractiveBlock("potato_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val BEETROOT_CRATE = nonInteractiveBlock("beetroot_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val CABBAGE_CRATE = nonInteractiveBlock("cabbage_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val TOMATO_CRATE = nonInteractiveBlock("tomato_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val ONION_CRATE = nonInteractiveBlock("onion_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val RICE_BALE = nonInteractiveBlock("rice_bale") {
        behaviors(BALE, BlockDrops, BlockSounds(SoundGroup.GRASS))
        stateProperties(FACING_CARTESIAN)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            defaultModel.rotated()
        }
    }
    val RICE_BAG = nonInteractiveBlock("rice_bag") { behaviors(BAG, BlockDrops, BlockSounds(SoundGroup.WOOL)) }
    val STRAW_BALE = block("straw_bale") {
        behaviors(BALE, BlockDrops, BlockSounds(SoundGroup.GRASS))
        stateProperties(AXIS)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            defaultModel.rotated()
        }
    }

    val WOODEN_BASKET = basketBlock("wooden_basket")

    val BAMBOO_BASKET = basketBlock("bamboo_basket")

    val OAK_CABINET = cabinetBlock("oak_cabinet", SoundGroup.WOOD)
    val SPRUCE_CABINET = cabinetBlock("spruce_cabinet", SoundGroup.WOOD)
    val BIRCH_CABINET = cabinetBlock("birch_cabinet", SoundGroup.WOOD)
    val JUNGLE_CABINET = cabinetBlock("jungle_cabinet", SoundGroup.WOOD)
    val ACACIA_CABINET = cabinetBlock("acacia_cabinet", SoundGroup.WOOD)
    val DARK_OAK_CABINET = cabinetBlock("dark_oak_cabinet", SoundGroup.WOOD)
    val MANGROVE_CABINET = cabinetBlock("mangrove_cabinet", SoundGroup.WOOD)
    val CHERRY_CABINET = cabinetBlock("cherry_cabinet", SoundGroup.WOOD)
    val BAMBOO_CABINET = cabinetBlock("bamboo_cabinet", SoundGroup.WOOD)
    val CRIMSON_CABINET = cabinetBlock("crimson_cabinet", SoundGroup.WOOD)
    val WARPED_CABINET = cabinetBlock("warped_cabinet", SoundGroup.WOOD)

    private fun basketBlock(name: String): NovaBlock = tileEntity(name, ::Cabinet) {
        behaviors(TileEntityLimited, CabinetBlock, TileEntityDrops, TileEntityInteractive, SPRUCE_PLANK, BlockSounds(SoundGroup.WOOD))
        tickrate(0)
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            getModel("block/$name").rotated()
        }
    }

    val TATAMI = block("tatami") {
        behaviors(PairedBlock, BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_CARTESIAN, PAIRED)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            val paired = getPropertyValueOrThrow(BlockStateProperties.PAIRED)
            val face = getPropertyValueOrThrow(DefaultBlockStateProperties.FACING)
            if (paired) {
                when (face) {
                    BlockFace.DOWN -> getModel("block/tatami_odd")
                    BlockFace.UP -> getModel("block/tatami_even").rotateX(-180.0)
                    BlockFace.NORTH -> getModel("block/tatami_odd").rotateX(-90.0)
                    BlockFace.SOUTH -> getModel("block/tatami_even").rotateX(90.0)
                    BlockFace.EAST -> getModel("block/tatami_odd").rotateZ(90.0)
                    BlockFace.WEST -> getModel("block/tatami_even").rotateZ(-90.0)
                    else -> getModel("block/tatami_half").rotated()
                }
            }
            else {
                getModel("block/tatami_half").rotated()
            }
        }
    }
    
    val FULL_TATAMI_MAT_HEAD = block("full_tatami_mat") {
        behaviors(TatamiMatHead, BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/tatami_mat_head").rotateY(180.0).rotated()
        }
    }
    
    val FULL_TATAMI_MAT_FOOT = block("full_tatami_mat_foot") {
        behaviors(TatamiMatFoot, BAG, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/tatami_mat_foot").rotated()
        }
    }
    
    val HALF_TATAMI_MAT = block("half_tatami_mat") {
        behaviors(BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            val face = getPropertyValueOrThrow(DefaultBlockStateProperties.FACING)
                when (face) {
                    BlockFace.SOUTH, BlockFace.NORTH -> getModel("block/tatami_mat_half")
                    else -> getModel("block/tatami_mat_half").rotateY(90.0)
                }
        }
    }
    
    val MUDDY_FARMLAND = block("muddy_farmland") {
        behaviors(MUD, BlockSounds(SoundGroup.MUD), MuddyFarmland)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK)
    }

    val ORGANIC_COMPOST = block("organic_compost") {
        behaviors(SOIL, BlockDrops, BlockSounds(SoundGroup.MUD), OrganicCompost)
        stateProperties(ScopedBlockStateProperties.COMPOSTING)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            getModel("block/organic_compost_${getPropertyValueOrThrow(BlockStateProperties.COMPOSTING)}")
        }
    }

    val RICH_SOIL = block("rich_soil") {
        behaviors(SOIL, BlockDrops, BlockSounds(SoundGroup.MUD), RichSoil)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK)
    }

    val RICH_SOIL_FARMLAND = block("rich_soil_farmland") {
        behaviors(SOIL, BlockSounds(SoundGroup.MUD), RichSoilFarmland)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            getModel("block/rich_soil_farmland_moist")
        }
    }
    
    val SANDY_SHRUB = plantBlock("sandy_shrub") { behaviors(SandyShrub(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_CABBAGES = plantBlock("wild_cabbages") { behaviors(WildCabbages(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_ONIONS = plantBlock("wild_onions") { behaviors(WildOnions(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_TOMATOES = plantBlock("wild_tomatoes") { behaviors(WildTomatoes(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_CARROTS = plantBlock("wild_carrots") { behaviors(WildCarrots(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_POTATOES = plantBlock("wild_potatoes") { behaviors(WildPotatoes(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_BEETROOTS = plantBlock("wild_beetroots") { behaviors(WildBeetroots(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_RICE = plantBlock("wild_rice") { behaviors(WildRice(), CROP, BlockSounds(SoundGroup.GRASS))}
    
    val BROWN_MUSHROOM_COLONY = mushroomColonyBlock("brown_mushroom_colony", Material.BROWN_MUSHROOM)
    val RED_MUSHROOM_COLONY = mushroomColonyBlock("red_mushroom_colony", Material.RED_MUSHROOM)
    val CABBAGES_CROP = cropBlock("cabbages", CabbageCrop, 7)
    val TOMATOES_CROP = cropBlock("tomatoes", TomatoCrop, 7,3)
    val ONION_CROP = cropBlock("onions", OnionCrop, 3)
    val RICE_CROP = cropBlock("rice", RiceCrop, 7,3)
    
    val APPLE_PIE = pieBlock("apple_pie", ApplePie)
    val SWEET_BERRY_CHEESECAKE = pieBlock("sweet_berry_cheesecake", SweetBerryCheesecake)
    val CHOCOLATE_PIE = pieBlock("chocolate_pie", ChocolatePie)
    
    val ROAST_CHICKEN_BLOCK = feastBlock("roast_chicken_block", RoastChickenBlock, true)
    val STUFFED_PUMPKIN_BLOCK = feastBlock("stuffed_pumpkin_block", StuffedPumpkinBlock, false)
    val HONEY_GLAZED_HAM_BLOCK = feastBlock("honey_glazed_ham_block", HoneyGlazedHamBlock, true)
    val SHEPHERDS_PIE_BLOCK = feastBlock("shepherds_pie_block", ShepherdsPieBlock, true)
    val RICE_ROLL_MEDLEY_BLOCK = feastBlock("rice_roll_medley_block", RiceRollMedleyBlock, true, 8)
    val GLEAMING_SALAD_BLOCK = feastBlock("gleaming_salad_block", GleamingSaladBlock, true)
    
    
    private fun nonInteractiveBlock(
        name: String,
        block: NovaBlockBuilder.() -> Unit
    ): NovaBlock = block(name) {
        block()
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK)
    }
    
    private fun plantBlock(
        name: String,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        stateBacked(BackingStateCategory.TRIPWIRE_UNATTACHED, BackingStateCategory.TRIPWIRE_ATTACHED)
    }

    private fun cabinetBlock(name: String, soundGroup: SoundGroup): NovaBlock = tileEntity(name, ::Cabinet) {
        behaviors(TileEntityLimited, CabinetBlock, TileEntityDrops, TileEntityInteractive, CRATE, BlockSounds(soundGroup))
        tickrate(0)
        stateProperties(FACING_HORIZONTAL, ScopedBlockStateProperties.OPEN)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            val suffix = if (getPropertyValueOrThrow(BlockStateProperties.OPEN)) "_open" else ""
            getModel("block/$name$suffix").rotated()
        }
    }

    private fun mushroomColonyBlock(name: String, mushroom: Material): NovaBlock = block(name) {
        behaviors(SOFT_PLANT, Ageable(3), MushroomColony(mushroom), BlockSounds(SoundGroup.GRASS))
        stateProperties(ScopedBlockStateProperties.AGE, ScopedBlockStateProperties.BUDDING_AGE, ScopedBlockStateProperties.MAX_AGE)
        stateBacked(BackingStateCategory.TRIPWIRE_UNATTACHED, BackingStateCategory.TRIPWIRE_ATTACHED) {
            val age = getPropertyValueOrThrow(BlockStateProperties.AGE).coerceAtMost(3)
            getModel("block/${name}_stage$age")
        }
    }
    
    private fun cropBlock(
        name: String,
        cropBehavior: BlockBehaviorHolder,
        maxAge: Int,
        buddingAge: Int = -1,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block("${name}_crop") {
        block()
        behaviors(CROP, Ageable(maxAge, buddingAge), cropBehavior, BlockSounds(SoundGroup.CROP))
        stateProperties(ScopedBlockStateProperties.AGE, ScopedBlockStateProperties.BUDDING_AGE, ScopedBlockStateProperties.MAX_AGE)
        stateBacked(BackingStateCategory.TRIPWIRE_UNATTACHED, BackingStateCategory.TRIPWIRE_ATTACHED) {
            val age = getPropertyValueOrThrow(BlockStateProperties.AGE)
            var id = if (age > maxAge) maxAge else age
            if (id > buddingAge) {
                id -= (buddingAge + 1)
                getModel("block/${name}_stage$id")
            }
            else {
                getModel("block/budding_${name}_stage$id")
            }
        }
    }
    
    private fun feastBlock(
        name: String,
        behaviorHolder: BlockBehaviorHolder,
        hasLeftover: Boolean,
        maxServing: Int = 4,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(behaviorHolder, BlockSounds(SoundGroup.WOOL), Breakable(0.5, emptySet(), null, false, Material.WHEAT))
        stateProperties(ScopedBlockStateProperties.SERVINGS, FACING_HORIZONTAL)
        entityBacked {
            val servings = (maxServing - minOf(getPropertyValueOrThrow(BlockStateProperties.SERVINGS), maxServing))
            val suffix = if (servings <= (maxServing - 1)) "_stage$servings" else if (hasLeftover) "_leftover" else "_stage3"
            getModel("block/${name}$suffix").rotated()
        }
    }
    
   private fun pieBlock(
        name: String,
        behaviorHolder: BlockBehaviorHolder,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
       behaviors(behaviorHolder, BlockSounds(SoundGroup.WOOL), Breakable(0.5, emptySet(), null, false, Material.CAKE))
        stateProperties(ScopedBlockStateProperties.BITES, FACING_HORIZONTAL)
       entityBacked {
            val bites = getPropertyValueOrThrow(BlockStateProperties.BITES)
            val suffix = if (bites > 0) "_slice$bites" else ""
            getModel("block/${name}$suffix").rotated()
        }
    }
    
}
