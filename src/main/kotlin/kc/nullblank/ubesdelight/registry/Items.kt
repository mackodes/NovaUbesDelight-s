package kc.nullblank.ubesdelight.registry

import kc.nullblank.ubesdelight.UbesDelight.item
import kc.nullblank.ubesdelight.UbesDelight.registerItem
import io.papermc.paper.datacomponent.item.consumable.ItemUseAnimation
import io.papermc.paper.registry.keys.SoundEventKeys
import net.kyori.adventure.text.Component
import xyz.xenondevs.nova.initialize.Init
import xyz.xenondevs.nova.initialize.InitStage
import xyz.xenondevs.nova.world.item.behavior.Consumable
import xyz.xenondevs.nova.world.item.behavior.Damageable
import xyz.xenondevs.nova.world.item.behavior.Enchantable
import xyz.xenondevs.nova.world.item.behavior.Tool
import xyz.xenondevs.nova.world.block.NovaBlock
import xyz.xenondevs.nova.world.item.NovaItem

@Suppress("unused", "UnstableApiUsage")
@Init(stage = InitStage.PRE_PACK)
object Items {
    
    val COOKING_POT = item(Blocks.COOKING_POT) {
        maxStackSize(1)
    }
    val CUTTING_BOARD = registerItem(Blocks.CUTTING_BOARD)
    
    val CARROT_CRATE = registerItem(Blocks.CARROT_CRATE)
    val POTATO_CRATE = registerItem(Blocks.POTATO_CRATE)
    val BEETROOT_CRATE = registerItem(Blocks.BEETROOT_CRATE)
    val CABBAGE_CRATE = registerItem(Blocks.CABBAGE_CRATE)
    val TOMATO_CRATE = registerItem(Blocks.TOMATO_CRATE)
    val ONION_CRATE = registerItem(Blocks.ONION_CRATE)
    val RICE_BALE = registerItem(Blocks.RICE_BALE)
    val RICE_BAG = registerItem(Blocks.RICE_BAG)
    val STRAW_BALE = registerItem(Blocks.STRAW_BALE)
    
    val TATAMI = registerItem(Blocks.TATAMI)
    
    val FULL_TATAMI_MAT = item(Blocks.FULL_TATAMI_MAT_HEAD, "full_tatami_mat") {
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/full_tatami_mat")
            }
        }
    }
    val HALF_TATAMI_MAT = item(Blocks.HALF_TATAMI_MAT) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/half_tatami_mat")
            }
        }
    }
    val CANVAS_RUG = registerItem(Blocks.CANVAS_RUG)
    
    val MUDDY_FARMLAND = registerItem(Blocks.MUDDY_FARMLAND)
    
    val FLINT_KNIFE = item("flint_knife") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val IRON_KNIFE = item("iron_knife") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val DIAMOND_KNIFE = item("diamond_knife") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val NETHERITE_KNIFE = item("netherite_knife") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val GOLDEN_KNIFE = item("golden_knife") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    
    val STRAW = registerItem("straw")
    val CANVAS = registerItem("canvas")
    val TREE_BARK = registerItem("tree_bark")
    
    val SANDY_SHRUB = item(Blocks.SANDY_SHRUB) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/sandy_shrub")
            }
        }
    }
    val WILD_CABBAGES = item(Blocks.WILD_CABBAGES) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_cabbages")
            }
        }
    }
    val WILD_ONIONS = item(Blocks.WILD_ONIONS) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_onions")
            }
        }
    }
    val WILD_TOMATOES = item(Blocks.WILD_TOMATOES) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_tomatoes")
            }
        }
    }
    val WILD_CARROTS = item(Blocks.WILD_CARROTS) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_carrots")
            }
        }
    }
    val WILD_POTATOES = item(Blocks.WILD_POTATOES) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_potatoes")
            }
        }
    }
    val WILD_BEETROOTS = item(Blocks.WILD_BEETROOTS) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_beetroots")
            }
        }
    }
    val WILD_RICE = item(Blocks.WILD_RICE) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_rice")
            }
        }
    }
    
    val CABBAGE = registerItem("cabbage", Consumable())
    val TOMATO = registerItem("tomato", Consumable())
    val ONION = item(Blocks.ONION_CROP, "onion") {
        name(Component.translatable("item.ubesdelight.onion"))
        behaviors(Consumable())
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/onion")
            }
        }
    }
    val RICE_PANICLE = registerItem("rice_panicle")
    val RICE = item(Blocks.RICE_CROP, "rice") {
        name(Component.translatable("item.ubesdelight.rice"))
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/rice")
            }
        }
    }
    val CABBAGE_SEEDS = item(Blocks.CABBAGES_CROP, "cabbage_seeds") {
        name(Component.translatable("item.ubesdelight.cabbage_seeds"))
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/cabbage_seeds")
            }
        }
    }
    val TOMATO_SEEDS = item(Blocks.TOMATOES_CROP, "tomato_seeds") {
        name(Component.translatable("item.ubesdelight.tomato_seeds"))
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/tomato_seeds")
            }
        }
    }
    val ROTTEN_TOMATO = registerItem("rotten_tomato")
    val FRIED_EGG = item("fried_egg") {
        behaviors(Consumable())
    }
    // TODO Add drinks effects
    val MILK_BOTTLE = item("milk_bottle") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
    }
    val HOT_COCOA = item("hot_cocoa") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
    }
    val APPLE_CIDER = item("apple_cider") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
    }
    val MELON_JUICE = item("melon_juice") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
    }
    val TOMATO_SAUCE = item("tomato_sauce") {
        behaviors(Consumable())
    }
    val WHEAT_DOUGH = item("wheat_dough") {
        behaviors(Consumable())
    }
    val RAW_PASTA = item("raw_pasta") {
        behaviors(Consumable())
    }
    val PUMPKIN_SLICE = item("pumpkin_slice") {
        behaviors(Consumable())
    }
    val CABBAGE_LEAF = item("cabbage_leaf") {
        behaviors(Consumable())
    }
    val MINCED_BEEF = item("minced_beef") {
        behaviors(Consumable())
    }
    val BEEF_PATTY = item("beef_patty") {
        behaviors(Consumable())
    }
    val CHICKEN_CUTS = item("chicken_cuts") {
        behaviors(Consumable())
    }
    val COOKED_CHICKEN_CUTS = item("cooked_chicken_cuts") {
        behaviors(Consumable())
    }
    val BACON = item("bacon") {
        behaviors(Consumable())
    }
    val COOKED_BACON = item("cooked_bacon") {
        behaviors(Consumable())
    }
    val COD_SLICE = item("cod_slice") {
        behaviors(Consumable())
    }
    val COOKED_COD_SLICE = item("cooked_cod_slice") {
        behaviors(Consumable())
    }
    val SALMON_SLICE = item("salmon_slice") {
        behaviors(Consumable())
    }
    val COOKED_SALMON_SLICE = item("cooked_salmon_slice") {
        behaviors(Consumable())
    }
    val MUTTON_CHOPS = item("mutton_chops") {
        behaviors(Consumable())
    }
    val COOKED_MUTTON_CHOPS = item("cooked_mutton_chops") {
        behaviors(Consumable())
    }
    val HAM = item("ham") {
        behaviors(Consumable())
    }
    val SMOKED_HAM = item("smoked_ham") {
        behaviors(Consumable())
    }
    val PIE_CRUST = item("pie_crust") {
        behaviors(Consumable())
    }
    val APPLE_PIE = item(Blocks.APPLE_PIE,"apple_pie") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/apple_pie")
            }
        }
    }
    val SWEET_BERRY_CHEESECAKE = item(Blocks.SWEET_BERRY_CHEESECAKE,"sweet_berry_cheesecake") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/sweet_berry_cheesecake")
            }
        }
    }
    val CHOCOLATE_PIE = item(Blocks.CHOCOLATE_PIE,"chocolate_pie") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/chocolate_pie")
            }
        }
    }
    
    val CAKE_SLICE = item("cake_slice") {
        behaviors(Consumable())
    }
    val APPLE_PIE_SLICE = item("apple_pie_slice") {
        behaviors(Consumable())
    }
    val SWEET_BERRY_CHEESECAKE_SLICE = item("sweet_berry_cheesecake_slice") {
        behaviors(Consumable())
    }
    val CHOCOLATE_PIE_SLICE = item("chocolate_pie_slice") {
        behaviors(Consumable())
    }
    val SWEET_BERRY_COOKIE = item("sweet_berry_cookie") {
        behaviors(Consumable())
    }
    val HONEY_COOKIE = item("honey_cookie") {
        behaviors(Consumable())
    }
    val MELON_POPSICLE = item("melon_popsicle") {
        behaviors(Consumable())
    }
    val GLOW_BERRY_CUSTARD = item("glow_berry_custard") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val FRUIT_SALAD = item("fruit_salad") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    
    val MIXED_SALAD = item("mixed_salad") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val NETHER_SALAD = item("nether_salad") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val BARBECUE_STICK = item("barbecue_stick") {
        behaviors(Consumable())
    }
    val EGG_SANDWICH = item("egg_sandwich") {
        behaviors(Consumable())
    }
    val CHICKEN_SANDWICH = item("chicken_sandwich") {
        behaviors(Consumable())
    }
    val HAMBURGER = item("hamburger") {
        behaviors(Consumable())
    }
    val BACON_SANDWICH = item("bacon_sandwich") {
        behaviors(Consumable())
    }
    val MUTTON_WRAP = item("mutton_wrap") {
        behaviors(Consumable())
    }
    val DUMPLINGS = item("dumplings") {
        behaviors(Consumable())
    }
    val STUFFED_POTATO = item("stuffed_potato") {
        behaviors(Consumable())
    }
    val CABBAGE_ROLLS = item("cabbage_rolls") {
        behaviors(Consumable())
    }
    val SALMON_ROLL = item("salmon_roll") {
        behaviors(Consumable())
    }
    val COD_ROLL = item("cod_roll") {
        behaviors(Consumable())
    }
    val KELP_ROLL = item("kelp_roll") {
        behaviors(Consumable())
    }
    val KELP_ROLL_SLICE = item("kelp_roll_slice") {
        behaviors(Consumable())
    }
    
    val COOKED_RICE = item("cooked_rice") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val BONE_BROTH = item("bone_broth") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val BEEF_STEW = item("beef_stew") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val CHICKEN_SOUP = item("chicken_soup") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val VEGETABLE_SOUP = item("vegetable_soup") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val FISH_STEW = item("fish_stew") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val FRIED_RICE = item("fried_rice") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val PUMPKIN_SOUP = item("pumpkin_soup") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val BAKED_COD_STEW = item("baked_cod_stew") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val NOODLE_SOUP = item("noodle_soup") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    
    val BACON_AND_EGGS = item("bacon_and_eggs") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val PASTA_WITH_MEATBALLS = item("pasta_with_meatballs") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val PASTA_WITH_MUTTON_CHOP = item("pasta_with_mutton_chop") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val MUSHROOM_RICE = item("mushroom_rice") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val ROASTED_MUTTON_CHOPS = item("roasted_mutton_chops") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val VEGETABLE_NOODLES = item("vegetable_noodles") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val STEAK_AND_POTATOES = item("steak_and_potatoes") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val RATATOUILLE = item("ratatouille") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val SQUID_INK_PASTA = item("squid_ink_pasta") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val GRILLED_SALMON = item("grilled_salmon") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    //TODO Meal blocks
    val ROAST_CHICKEN_BLOCK = item(Blocks.ROAST_CHICKEN_BLOCK,"roast_chicken_block") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/roast_chicken_block")
            }
        }
    }
    val ROAST_CHICKEN = item("roast_chicken") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val STUFFED_PUMPKIN_BLOCK = item(Blocks.STUFFED_PUMPKIN_BLOCK,"stuffed_pumpkin_block") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/stuffed_pumpkin_block")
            }
        }
    }
    val STUFFED_PUMPKIN = item("stuffed_pumpkin") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val HONEY_GLAZED_HAM_BLOCK = item(Blocks.HONEY_GLAZED_HAM_BLOCK,"honey_glazed_ham_block") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/honey_glazed_ham_block")
            }
        }
    }
    val HONEY_GLAZED_HAM = item("honey_glazed_ham") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val SHEPHERDS_PIE_BLOCK = item(Blocks.SHEPHERDS_PIE_BLOCK,"shepherds_pie_block") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/shepherds_pie_block")
            }
        }
    }
    val SHEPHERDS_PIE = item("shepherds_pie") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val RICE_ROLL_MEDLEY_BLOCK = item(Blocks.RICE_ROLL_MEDLEY_BLOCK,"rice_roll_medley_block") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/rice_roll_medley_block")
            }
        }
    }
    val DOG_FOOD = item("dog_food") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    
    // Ube's Delight
    val KALAN = registerItem(Blocks.KALAN)
    val BAKING_MAT_BAMBOO = registerItem(Blocks.BAKING_MAT_BAMBOO)
    val BAKING_MAT_KELP = registerItem(Blocks.BAKING_MAT_KELP)
    val BANANA_LEAF_PLATE = registerItem(Blocks.BANANA_LEAF_PLATE)
    val ROLLING_PIN_WOOD = item("rolling_pin_wood") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val ROLLING_PIN_IRON = item("rolling_pin_iron") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val ROLLING_PIN_GOLD = item("rolling_pin_gold") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val ROLLING_PIN_DIAMOND = item("rolling_pin_diamond") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val ROLLING_PIN_NETHERITE = item("rolling_pin_netherite") {
        behaviors(Tool(), Damageable(), Enchantable())
        maxStackSize(1)
    }
    val WILD_UBE = item(Blocks.WILD_UBE) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_ube")
            }
        }
    }
    val WILD_GARLIC = item(Blocks.WILD_GARLIC) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_garlic")
            }
        }
    }
    val WILD_GINGER = item(Blocks.WILD_GINGER) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_ginger")
            }
        }
    }
    val WILD_LEMONGRASS = item(Blocks.WILD_LEMONGRASS) {
        modelDefinition {
            model = buildModel {
                createLayeredModel("block/wild_lemongrass_top")
            }
        }
    }
    val UBE_CRATE = registerItem(Blocks.UBE_CRATE)
    val GARLIC_CRATE = registerItem(Blocks.GARLIC_CRATE)
    val GINGER_CRATE = registerItem(Blocks.GINGER_CRATE)
    val LEMONGRASS_CRATE = registerItem(Blocks.LEMONGRASS_CRATE)
    val UBE_CAKE = item(Blocks.UBE_CAKE, "ube_cake") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/ube_cake")
            }
        }
    }
    val LECHE_FLAN_FEAST = item(Blocks.LECHE_FLAN_FEAST, "leche_flan_feast") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/leche_flan_feast")
            }
        }
    }
    val LUMPIA_FEAST = item(Blocks.LUMPIA_FEAST, "lumpia_feast") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/lumpia_feast")
            }
        }
    }
    val HALO_HALO_FEAST = item(Blocks.HALO_HALO_FEAST, "halo_halo_feast") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/halo_halo_feast")
            }
        }
    }
    val MILK_TEA_UBE_FEAST = item(Blocks.MILK_TEA_UBE_FEAST, "milk_tea_ube_feast") {
        maxStackSize(1)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/milk_tea_ube_feast")
            }
        }
    }
    val LEAF_FEAST = item(Blocks.LEAF_FEAST, "leaf_feast") {
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/leaf_feast")
            }
        }
    }
    val LEAF_FEAST_ENSAYMADA = leafFeastItem(Blocks.LEAF_FEAST_ENSAYMADA, "leaf_feast_ensaymada")
    val LEAF_FEAST_ENSAYMADA_HALF = leafFeastItem(Blocks.LEAF_FEAST_ENSAYMADA, "leaf_feast_ensaymada_half")
    val LEAF_FEAST_ENSAYMADA_UBE = leafFeastItem(Blocks.LEAF_FEAST_ENSAYMADA_UBE, "leaf_feast_ensaymada_ube")
    val LEAF_FEAST_ENSAYMADA_UBE_HALF = leafFeastItem(Blocks.LEAF_FEAST_ENSAYMADA_UBE, "leaf_feast_ensaymada_ube_half")
    val LEAF_FEAST_PANDESAL = leafFeastItem(Blocks.LEAF_FEAST_PANDESAL, "leaf_feast_pandesal")
    val LEAF_FEAST_PANDESAL_HALF = leafFeastItem(Blocks.LEAF_FEAST_PANDESAL, "leaf_feast_pandesal_half")
    val LEAF_FEAST_PANDESAL_UBE = leafFeastItem(Blocks.LEAF_FEAST_PANDESAL_UBE, "leaf_feast_pandesal_ube")
    val LEAF_FEAST_PANDESAL_UBE_HALF = leafFeastItem(Blocks.LEAF_FEAST_PANDESAL_UBE, "leaf_feast_pandesal_ube_half")
    val LEAF_FEAST_HOPIA_MUNGGO = leafFeastItem(Blocks.LEAF_FEAST_HOPIA_MUNGGO, "leaf_feast_hopia_munggo")
    val LEAF_FEAST_HOPIA_MUNGGO_HALF = leafFeastItem(Blocks.LEAF_FEAST_HOPIA_MUNGGO, "leaf_feast_hopia_munggo_half")
    val LEAF_FEAST_HOPIA_UBE = leafFeastItem(Blocks.LEAF_FEAST_HOPIA_UBE, "leaf_feast_hopia_ube")
    val LEAF_FEAST_HOPIA_UBE_HALF = leafFeastItem(Blocks.LEAF_FEAST_HOPIA_UBE, "leaf_feast_hopia_ube_half")
    val LEAF_FEAST_COOKED_RICE = leafFeastItem(Blocks.LEAF_FEAST_COOKED_RICE, "leaf_feast_cooked_rice")
    val LEAF_FEAST_COOKED_RICE_HALF = leafFeastItem(Blocks.LEAF_FEAST_COOKED_RICE, "leaf_feast_cooked_rice_half")
    val LEAF_FEAST_FRIED_RICE = leafFeastItem(Blocks.LEAF_FEAST_FRIED_RICE, "leaf_feast_fried_rice")
    val LEAF_FEAST_FRIED_RICE_HALF = leafFeastItem(Blocks.LEAF_FEAST_FRIED_RICE, "leaf_feast_fried_rice_half")
    val LEAF_FEAST_SINANGAG = leafFeastItem(Blocks.LEAF_FEAST_SINANGAG, "leaf_feast_sinangag")
    val LEAF_FEAST_SINANGAG_HALF = leafFeastItem(Blocks.LEAF_FEAST_SINANGAG, "leaf_feast_sinangag_half")
    val POISONOUS_UBE = registerItem("poisonous_ube")
    val UBE = item(Blocks.UBE_CROP, "ube") {
        name(Component.translatable("item.ubesdelight.ube"))
        behaviors(Consumable())
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/ube")
            }
        }
    }
    val GARLIC = item(Blocks.GARLIC_CROP, "garlic") {
        name(Component.translatable("item.ubesdelight.garlic"))
        behaviors(Consumable())
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/garlic")
            }
        }
    }
    val GINGER = item(Blocks.GINGER_CROP, "ginger") {
        name(Component.translatable("item.ubesdelight.ginger"))
        behaviors(Consumable())
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/ginger")
            }
        }
    }
    val LEMONGRASS = registerItem("lemongrass", Consumable())
    val LEMONGRASS_SEEDS = item(Blocks.LEMONGRASS_STALK_CROP, "lemongrass_seeds") {
        name(Component.translatable("item.ubesdelight.lemongrass_seeds"))
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/lemongrass_seeds")
            }
        }
    }
    val CONDENSED_MILK_BOTTLE = item("condensed_milk_bottle") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val FISH_SAUCE_BOTTLE = item("fish_sauce_bottle") {
        behaviors(Consumable())
        maxStackSize(16)
    }
    val MILK_POWDER = registerItem("milk_powder")
    val SUGAR_BROWN = registerItem("sugar_brown")
    val LUMPIA_WRAPPER = registerItem("lumpia_wrapper")
    val MILK_TEA_UBE: NovaItem = item(Blocks.GLASS_CUP_MILK_TEA_UBE, "milk_tea_ube") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/milk_tea_ube")
            }
        }
    }
    val HALO_HALO: NovaItem = item(Blocks.GLASS_CUP_HALO_HALO, "halo_halo") {
        behaviors(Consumable(animation = ItemUseAnimation.DRINK, sound = SoundEventKeys.ENTITY_GENERIC_DRINK))
        maxStackSize(16)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/halo_halo")
            }
        }
    }
    val GARLIC_CHOP = registerItem("garlic_chop", Consumable())
    val GINGER_CHOP = registerItem("ginger_chop", Consumable())
    val SINANGAG = registerItem("sinangag", Consumable())
    val KINILAW = registerItem("kinilaw", Consumable())
    val LUMPIA = registerItem("lumpia", Consumable())
    val TOCINO = registerItem("tocino", Consumable())
    val CHICKEN_INASAL = registerItem("chicken_inasal", Consumable())
    val CHICKEN_INASAL_RICE = registerItem("chicken_inasal_rice", Consumable())
    val TOSILOG = registerItem("tosilog", Consumable())
    val BANGSILOG = registerItem("bangsilog", Consumable())
    val SISIG = registerItem("sisig", Consumable())
    val BULALO = registerItem("bulalo", Consumable())
    val ARROZ_CALDO = registerItem("arroz_caldo", Consumable())
    val MECHADO = registerItem("mechado", Consumable())
    val COOKIE_UBE = registerItem("cookie_ube", Consumable())
    val COOKIE_GINGER = registerItem("cookie_ginger", Consumable())
    val LECHE_FLAN = registerItem("leche_flan", Consumable())
    val UBE_CAKE_SLICE = registerItem("ube_cake_slice", Consumable())
    val RAW_POLVORONE = registerItem("raw_polvorone", Consumable())
    val POLVORONE = registerItem("polvorone", Consumable())
    val RAW_POLVORONE_PINIPIG = registerItem("raw_polvorone_pinipig", Consumable())
    val POLVORONE_PINIPIG = registerItem("polvorone_pinipig", Consumable())
    val RAW_POLVORONE_UBE = registerItem("raw_polvorone_ube", Consumable())
    val POLVORONE_UBE = registerItem("polvorone_ube", Consumable())
    val RAW_POLVORONE_CC = registerItem("raw_polvorone_cc", Consumable())
    val POLVORONE_CC = registerItem("polvorone_cc", Consumable())
    val PANDESAL_RAW = registerItem("pandesal_raw", Consumable())
    val PANDESAL = registerItem("pandesal", Consumable())
    val PANDESAL_UBE_RAW = registerItem("pandesal_ube_raw", Consumable())
    val PANDESAL_UBE = registerItem("pandesal_ube", Consumable())
    val ENSAYMADA_RAW = registerItem("ensaymada_raw", Consumable())
    val ENSAYMADA = registerItem("ensaymada", Consumable())
    val ENSAYMADA_UBE_RAW = registerItem("ensaymada_ube_raw", Consumable())
    val ENSAYMADA_UBE = registerItem("ensaymada_ube", Consumable())
    val HOPIA_MUNGGO_RAW = registerItem("hopia_munggo_raw", Consumable())
    val HOPIA_MUNGGO = registerItem("hopia_munggo", Consumable())
    val HOPIA_UBE_RAW = registerItem("hopia_ube_raw", Consumable())
    val HOPIA_UBE = registerItem("hopia_ube", Consumable())
    val POLVORONE_STAGE0 = item("polvorone_stage0") {
        hidden(true)
    }
    val POLVORONE_STAGE1 = item("polvorone_stage1") {
        hidden(true)
    }
    val POLVORONE_STAGE2 = item("polvorone_stage2") {
        hidden(true)
    }
    val POLVORONE_PINIPIG_STAGE0 = item("polvorone_pinipig_stage0") {
        hidden(true)
    }
    val POLVORONE_PINIPIG_STAGE1 = item("polvorone_pinipig_stage1") {
        hidden(true)
    }
    val POLVORONE_PINIPIG_STAGE2 = item("polvorone_pinipig_stage2") {
        hidden(true)
    }
    val POLVORONE_UBE_STAGE0 = item("polvorone_ube_stage0") {
        hidden(true)
    }
    val POLVORONE_UBE_STAGE1 = item("polvorone_ube_stage1") {
        hidden(true)
    }
    val POLVORONE_UBE_STAGE2 = item("polvorone_ube_stage2") {
        hidden(true)
    }
    val POLVORONE_CC_STAGE0 = item("polvorone_cc_stage0") {
        hidden(true)
    }
    val POLVORONE_CC_STAGE1 = item("polvorone_cc_stage1") {
        hidden(true)
    }
    val POLVORONE_CC_STAGE2 = item("polvorone_cc_stage2") {
        hidden(true)
    }
    val PANDESAL_STAGE0 = item("pandesal_stage0") {
        hidden(true)
    }
    val PANDESAL_STAGE1 = item("pandesal_stage1") {
        hidden(true)
    }
    val PANDESAL_STAGE2 = item("pandesal_stage2") {
        hidden(true)
    }
    val PANDESAL_UBE_STAGE0 = item("pandesal_ube_stage0") {
        hidden(true)
    }
    val PANDESAL_UBE_STAGE1 = item("pandesal_ube_stage1") {
        hidden(true)
    }
    val PANDESAL_UBE_STAGE2 = item("pandesal_ube_stage2") {
        hidden(true)
    }
    val ENSAYMADA_STAGE0 = item("ensaymada_stage0") {
        hidden(true)
    }
    val ENSAYMADA_STAGE1 = item("ensaymada_stage1") {
        hidden(true)
    }
    val ENSAYMADA_STAGE2 = item("ensaymada_stage2") {
        hidden(true)
    }
    val ENSAYMADA_STAGE3 = item("ensaymada_stage3") {
        hidden(true)
    }
    val ENSAYMADA_UBE_STAGE0 = item("ensaymada_ube_stage0") {
        hidden(true)
    }
    val ENSAYMADA_UBE_STAGE1 = item("ensaymada_ube_stage1") {
        hidden(true)
    }
    val ENSAYMADA_UBE_STAGE2 = item("ensaymada_ube_stage2") {
        hidden(true)
    }
    val ENSAYMADA_UBE_STAGE3 = item("ensaymada_ube_stage3") {
        hidden(true)
    }
    val HOPIA_MUNGGO_STAGE0 = item("hopia_munggo_stage0") {
        hidden(true)
    }
    val HOPIA_MUNGGO_STAGE1 = item("hopia_munggo_stage1") {
        hidden(true)
    }
    val HOPIA_MUNGGO_STAGE2 = item("hopia_munggo_stage2") {
        hidden(true)
    }
    val HOPIA_UBE_STAGE0 = item("hopia_ube_stage0") {
        hidden(true)
    }
    val HOPIA_UBE_STAGE1 = item("hopia_ube_stage1") {
        hidden(true)
    }
    val HOPIA_UBE_STAGE2 = item("hopia_ube_stage2") {
        hidden(true)
    }

    private fun leafFeastItem(block: NovaBlock, name: String) = item(block, name) {
        maxStackSize(if (name.endsWith("_half")) 16 else 8)
        modelDefinition {
            model = buildModel {
                createLayeredModel("item/$name")
            }
        }
    }
    
}
