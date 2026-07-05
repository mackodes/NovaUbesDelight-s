package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.block
import kc.nullblank.ubesdelight.UbesDelight.tileEntity
import kc.nullblank.ubesdelight.block.BlockStateProperties
import kc.nullblank.ubesdelight.block.CookingPotSupport
import kc.nullblank.ubesdelight.block.ScopedBlockStateProperties
import kc.nullblank.ubesdelight.block.ScopedBlockStateProperties.PAIRED
import kc.nullblank.ubesdelight.block.behavior.Ageable
import kc.nullblank.ubesdelight.block.behavior.BakingMat
import kc.nullblank.ubesdelight.block.behavior.CookingPotBehavior
import kc.nullblank.ubesdelight.block.behavior.CuttingBoard
import kc.nullblank.ubesdelight.block.behavior.DrinkableFeast
import kc.nullblank.ubesdelight.block.behavior.GlassCupBlock
import kc.nullblank.ubesdelight.block.behavior.KalanBehavior
import kc.nullblank.ubesdelight.block.behavior.LeafFeastBlock
import kc.nullblank.ubesdelight.block.behavior.MuddyFarmland
import kc.nullblank.ubesdelight.block.behavior.PairedBlock
import kc.nullblank.ubesdelight.block.behavior.TatamiMatFoot
import kc.nullblank.ubesdelight.block.behavior.TatamiMatHead
import kc.nullblank.ubesdelight.block.behavior.crop.CabbageCrop
import kc.nullblank.ubesdelight.block.behavior.crop.GarlicCrop
import kc.nullblank.ubesdelight.block.behavior.crop.GingerCrop
import kc.nullblank.ubesdelight.block.behavior.crop.LemongrassLeafCrop
import kc.nullblank.ubesdelight.block.behavior.crop.LemongrassStalkCrop
import kc.nullblank.ubesdelight.block.behavior.crop.OnionCrop
import kc.nullblank.ubesdelight.block.behavior.crop.RiceCrop
import kc.nullblank.ubesdelight.block.behavior.crop.TomatoCrop
import kc.nullblank.ubesdelight.block.behavior.crop.UbeCrop
import kc.nullblank.ubesdelight.block.behavior.feastblock.HoneyGlazedHamBlock
import kc.nullblank.ubesdelight.block.behavior.feastblock.LecheFlanFeastBlock
import kc.nullblank.ubesdelight.block.behavior.feastblock.RiceRollMedleyBlock
import kc.nullblank.ubesdelight.block.behavior.feastblock.RoastChickenBlock
import kc.nullblank.ubesdelight.block.behavior.feastblock.ShepherdsPieBlock
import kc.nullblank.ubesdelight.block.behavior.feastblock.StuffedPumpkinBlock
import kc.nullblank.ubesdelight.block.behavior.pie.ApplePie
import kc.nullblank.ubesdelight.block.behavior.pie.ChocolatePie
import kc.nullblank.ubesdelight.block.behavior.pie.SweetBerryCheesecake
import kc.nullblank.ubesdelight.block.behavior.pie.UbeCake
import kc.nullblank.ubesdelight.block.behavior.wildcrop.SandyShrub
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildBeetroots
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildCabbages
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildCarrots
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildGarlic
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildGinger
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildLemongrass
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildOnions
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildPotatoes
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildRice
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildTomatoes
import kc.nullblank.ubesdelight.block.behavior.wildcrop.WildUbe
import kc.nullblank.ubesdelight.tileentity.CookingPot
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
        stateBacked(BackingStateCategory.LEAVES) {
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
    val KALAN = block("kalan") {
        behaviors(KalanBehavior, LIGHT_METAL, BlockDrops, BlockSounds(SoundGroup.STONE))
        stateProperties(FACING_HORIZONTAL, ScopedBlockStateProperties.HEATED)
        stateBacked(BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK) {
            val heated = getPropertyValueOrThrow(BlockStateProperties.HEATED)
            if (heated) getModel("block/kalan_on").rotated() else getModel("block/kalan").rotated()
        }
    }
    val BAKING_MAT_BAMBOO = block("baking_mat_bamboo") {
        behaviors(BakingMat, BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/baking_mat_bamboo").rotated()
        }
    }
    val BAKING_MAT_KELP = block("baking_mat_kelp") {
        behaviors(BakingMat, BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/baking_mat_kelp").rotated()
        }
    }
    val BANANA_LEAF_PLATE = block("banana_leaf_plate") {
        behaviors(BAG, BlockDrops, BlockSounds(SoundGroup.GRASS))
        stateProperties(FACING_HORIZONTAL)
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED) {
            getModel("block/banana_leaf_plate").rotated()
        }
    }
    
    val CARROT_CRATE = nonInteractiveBlock("carrot_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val POTATO_CRATE = nonInteractiveBlock("potato_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val BEETROOT_CRATE = nonInteractiveBlock("beetroot_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val CABBAGE_CRATE = nonInteractiveBlock("cabbage_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val TOMATO_CRATE = nonInteractiveBlock("tomato_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val ONION_CRATE = nonInteractiveBlock("onion_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val UBE_CRATE = nonInteractiveBlock("ube_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val GARLIC_CRATE = nonInteractiveBlock("garlic_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val GINGER_CRATE = nonInteractiveBlock("ginger_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
    val LEMONGRASS_CRATE = nonInteractiveBlock("lemongrass_crate") { behaviors(CRATE, BlockDrops, BlockSounds(SoundGroup.WOOD)) }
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
    
    val CANVAS_RUG = block("canvas_rug") {
        behaviors(BAG, BlockDrops, BlockSounds(SoundGroup.WOOL))
        stateBacked(BackingStateCategory.TRIPWIRE_ATTACHED, BackingStateCategory.TRIPWIRE_UNATTACHED)
    }
    
    val MUDDY_FARMLAND = block("muddy_farmland") {
        behaviors(MUD, BlockSounds(SoundGroup.MUD), MuddyFarmland)
        stateBacked(BackingStateCategory.LEAVES, BackingStateCategory.MUSHROOM_BLOCK, BackingStateCategory.NOTE_BLOCK)
    }
    
    val SANDY_SHRUB = plantBlock("sandy_shrub") { behaviors(SandyShrub(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_CABBAGES = plantBlock("wild_cabbages") { behaviors(WildCabbages(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_ONIONS = plantBlock("wild_onions") { behaviors(WildOnions(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_TOMATOES = plantBlock("wild_tomatoes") { behaviors(WildTomatoes(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_CARROTS = plantBlock("wild_carrots") { behaviors(WildCarrots(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_POTATOES = plantBlock("wild_potatoes") { behaviors(WildPotatoes(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_BEETROOTS = plantBlock("wild_beetroots") { behaviors(WildBeetroots(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_RICE = plantBlock("wild_rice") { behaviors(WildRice(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_UBE = plantBlock("wild_ube") { behaviors(WildUbe(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_GARLIC = plantBlock("wild_garlic") { behaviors(WildGarlic(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_GINGER = plantBlock("wild_ginger") { behaviors(WildGinger(), CROP, BlockSounds(SoundGroup.GRASS))}
    val WILD_LEMONGRASS = plantBlock("wild_lemongrass") { behaviors(WildLemongrass(), CROP, BlockSounds(SoundGroup.GRASS))}
    
    // val BROWN_MUSHROOM_COLONY = cropBlock("brown_mushroom_colony", TomatoCrop, 3)
    // val RED_MUSHROOM_COLONY = cropBlock("red_mushroom_colony", TomatoCrop, 3)
    val CABBAGES_CROP = cropBlock("cabbages", CabbageCrop, 7)
    val TOMATOES_CROP = cropBlock("tomatoes", TomatoCrop, 7,3)
    val ONION_CROP = cropBlock("onions", OnionCrop, 3)
    val RICE_CROP = cropBlock("rice", RiceCrop, 7,3)
    val UBE_CROP = cropBlockExact("ube_crop", UbeCrop, 3)
    val GARLIC_CROP = cropBlockExact("garlic_crop", GarlicCrop, 3)
    val GINGER_CROP = cropBlockExact("ginger_crop", GingerCrop, 3)
    val LEMONGRASS_STALK_CROP = cropBlockExact("lemongrass_stalk_crop", LemongrassStalkCrop, 5)
    val LEMONGRASS_LEAF_CROP = cropBlockExact("lemongrass_leaf_crop", LemongrassLeafCrop, 3, modelName = "lemongrass_crop")
    
    val APPLE_PIE = pieBlock("apple_pie", ApplePie)
    val SWEET_BERRY_CHEESECAKE = pieBlock("sweet_berry_cheesecake", SweetBerryCheesecake)
    val CHOCOLATE_PIE = pieBlock("chocolate_pie", ChocolatePie)
    val UBE_CAKE = pieBlock("ube_cake", UbeCake, maxBites = 7)
    val LECHE_FLAN_FEAST = lecheFlanFeastBlock("leche_flan_feast", LecheFlanFeastBlock)
    
    val ROAST_CHICKEN_BLOCK = feastBlock("roast_chicken_block", RoastChickenBlock, true)
    val STUFFED_PUMPKIN_BLOCK = feastBlock("stuffed_pumpkin_block", StuffedPumpkinBlock, false)
    val HONEY_GLAZED_HAM_BLOCK = feastBlock("honey_glazed_ham_block", HoneyGlazedHamBlock, true)
    val SHEPHERDS_PIE_BLOCK = feastBlock("shepherds_pie_block", ShepherdsPieBlock, true)
    val RICE_ROLL_MEDLEY_BLOCK = feastBlock("rice_roll_medley_block", RiceRollMedleyBlock, true, 8)
    val GLASS_CUP_HALO_HALO = glassCupBlock("glass_cup_halo_halo", servingItem = { Items.HALO_HALO.createItemStack() })
    val GLASS_CUP_MILK_TEA_UBE = glassCupBlock("glass_cup_milk_tea_ube", servingItem = { Items.MILK_TEA_UBE.createItemStack() })
    val HALO_HALO_FEAST = drinkableFeastBlock("halo_halo_feast", servingItem = { Items.HALO_HALO.createItemStack() })
    val MILK_TEA_UBE_FEAST = drinkableFeastBlock("milk_tea_ube_feast", servingItem = { Items.MILK_TEA_UBE.createItemStack() })
    val LEAF_FEAST = leafPlateBlock("leaf_feast")
    val LUMPIA_FEAST = leafFeastBlock("lumpia_feast", "leaf_feast_lumpia_feast", { Items.LUMPIA.createItemStack() }, 3)
    val LEAF_FEAST_ENSAYMADA = leafFeastBlock("leaf_feast_ensaymada", "leaf_feast_ensaymada", { Items.ENSAYMADA.createItemStack() }, 6, "leaf_feast_ensaymada_half")
    val LEAF_FEAST_ENSAYMADA_UBE = leafFeastBlock("leaf_feast_ensaymada_ube", "leaf_feast_ensaymada_ube", { Items.ENSAYMADA_UBE.createItemStack() }, 6, "leaf_feast_ensaymada_ube_half")
    val LEAF_FEAST_PANDESAL = leafFeastBlock("leaf_feast_pandesal", "leaf_feast_pandesal", { Items.PANDESAL.createItemStack() }, 6, "leaf_feast_pandesal_half")
    val LEAF_FEAST_PANDESAL_UBE = leafFeastBlock("leaf_feast_pandesal_ube", "leaf_feast_pandesal_ube", { Items.PANDESAL_UBE.createItemStack() }, 6, "leaf_feast_pandesal_ube_half")
    val LEAF_FEAST_HOPIA_MUNGGO = leafFeastBlock("leaf_feast_hopia_munggo", "leaf_feast_hopia_munggo", { Items.HOPIA_MUNGGO.createItemStack() }, 6, "leaf_feast_hopia_munggo_half")
    val LEAF_FEAST_HOPIA_UBE = leafFeastBlock("leaf_feast_hopia_ube", "leaf_feast_hopia_ube", { Items.HOPIA_UBE.createItemStack() }, 6, "leaf_feast_hopia_ube_half")
    val LEAF_FEAST_COOKED_RICE = leafFeastBlock("leaf_feast_cooked_rice", "leaf_feast_cooked_rice", { Items.COOKED_RICE.createItemStack() }, 6, "leaf_feast_cooked_rice_half")
    val LEAF_FEAST_FRIED_RICE = leafFeastBlock("leaf_feast_fried_rice", "leaf_feast_fried_rice", { Items.FRIED_RICE.createItemStack() }, 6, "leaf_feast_fried_rice_half")
    val LEAF_FEAST_SINANGAG = leafFeastBlock("leaf_feast_sinangag", "leaf_feast_sinangag", { Items.SINANGAG.createItemStack() }, 6, "leaf_feast_sinangag_half")
    
    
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
    
    private fun cropBlockExact(
        name: String,
        cropBehavior: BlockBehaviorHolder,
        maxAge: Int,
        modelName: String = name,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(CROP, Ageable(maxAge, -1), cropBehavior, BlockSounds(SoundGroup.CROP))
        stateProperties(ScopedBlockStateProperties.AGE, ScopedBlockStateProperties.BUDDING_AGE, ScopedBlockStateProperties.MAX_AGE)
        stateBacked(BackingStateCategory.TRIPWIRE_UNATTACHED, BackingStateCategory.TRIPWIRE_ATTACHED) {
            val age = getPropertyValueOrThrow(BlockStateProperties.AGE).coerceAtMost(maxAge)
            getModel("block/${modelName}_stage$age")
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

    private fun drinkableFeastBlock(
        name: String,
        servingItem: () -> org.bukkit.inventory.ItemStack,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(DrinkableFeast(servingItem), BlockDrops, BlockSounds(SoundGroup.GLASS), Breakable(0.5, emptySet(), null, false, Material.GLASS))
        stateProperties(ScopedBlockStateProperties.SERVINGS, FACING_HORIZONTAL)
        entityBacked {
            val servings = getPropertyValueOrThrow(BlockStateProperties.SERVINGS).coerceIn(0, 4)
            val suffix = if (servings <= 0) "_leftover" else "_stage${4 - servings}"
            getModel("block/${name}$suffix").rotated()
        }
    }

    private fun glassCupBlock(
        name: String,
        servingItem: () -> org.bukkit.inventory.ItemStack,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(GlassCupBlock(servingItem), BlockSounds(SoundGroup.GLASS), Breakable(0.3, emptySet(), null, false, Material.GLASS))
        stateProperties(ScopedBlockStateProperties.SERVINGS, FACING_HORIZONTAL)
        entityBacked {
            val servings = getPropertyValueOrThrow(BlockStateProperties.SERVINGS).coerceIn(0, 3)
            getModel("block/${name}_servings${servings + 1}").rotated()
        }
    }

    private fun leafPlateBlock(
        name: String,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(BlockDrops, BlockSounds(SoundGroup.GRASS), Breakable(0.3, emptySet(), null, false, Material.AZALEA_LEAVES))
        stateProperties(FACING_HORIZONTAL)
        entityBacked {
            getModel("block/$name").rotated()
        }
    }

    private fun leafFeastBlock(
        name: String,
        modelName: String,
        servingItem: () -> org.bukkit.inventory.ItemStack,
        maxServings: Int,
        halfItemId: String? = null,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(LeafFeastBlock(servingItem, maxServings, halfItemId), BlockSounds(SoundGroup.GRASS), Breakable(0.3, emptySet(), null, false, Material.AZALEA_LEAVES))
        stateProperties(ScopedBlockStateProperties.SERVINGS, FACING_HORIZONTAL)
        entityBacked {
            val servings = getPropertyValueOrThrow(BlockStateProperties.SERVINGS).coerceIn(1, maxServings)
            getModel("block/leaf_feast/${modelName}_base_$servings").rotated()
        }
    }

    private fun lecheFlanFeastBlock(
        name: String,
        behaviorHolder: BlockBehaviorHolder,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
        behaviors(behaviorHolder, BlockSounds(SoundGroup.WOOL), Breakable(0.5, emptySet(), null, false, Material.CAKE))
        stateProperties(BlockStateProperties.BITES.scope(0..4), FACING_HORIZONTAL)
        entityBacked {
            val bites = getPropertyValueOrThrow(BlockStateProperties.BITES).coerceIn(0, 4)
            val suffix = if (bites > 0) "_bite$bites" else ""
            getModel("block/${name}$suffix").rotated()
        }
    }
    
   private fun pieBlock(
        name: String,
        behaviorHolder: BlockBehaviorHolder,
        maxBites: Int = 4,
        block: NovaBlockBuilder.() -> Unit ={}
    ): NovaBlock = block(name) {
        block()
       behaviors(behaviorHolder, BlockSounds(SoundGroup.WOOL), Breakable(0.5, emptySet(), null, false, Material.CAKE))
        stateProperties(BlockStateProperties.BITES.scope(0 until maxBites), FACING_HORIZONTAL)
       entityBacked {
            val bites = getPropertyValueOrThrow(BlockStateProperties.BITES)
            val suffix = if (bites > 0) "_slice$bites" else ""
            getModel("block/${name}$suffix").rotated()
        }
    }
    
}
