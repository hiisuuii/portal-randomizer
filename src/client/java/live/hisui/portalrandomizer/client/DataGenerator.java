package live.hisui.portalrandomizer.client;

import live.hisui.portalrandomizer.PortalRandomizer;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class DataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(ItemTagProvider::new);
    }

    static class ItemTagProvider extends FabricTagProvider.ItemTagProvider {
        public ItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }



        @Override
        protected void addTags(HolderLookup.Provider wrapperLookup) {
            valueLookupBuilder(PortalRandomizer.INVALID)
                .forceAddTag(ItemTags.SHULKER_BOXES)
                    .add(Items.SUSPICIOUS_GRAVEL)
                    .add(Items.SUSPICIOUS_SAND)
                    .add(Items.LARGE_FERN)
                    .add(Items.TALL_GRASS)
                    .add(Items.PLAYER_HEAD)
                    .add(Items.DIRT_PATH)
                    .add(Items.FARMLAND)
                    .add(Items.FROGSPAWN)

                    .add(Items.ALLAY_SPAWN_EGG)
                    .add(Items.ARMADILLO_SPAWN_EGG)
                    .add(Items.AXOLOTL_SPAWN_EGG)
                    .add(Items.BAT_SPAWN_EGG)
                    .add(Items.BEE_SPAWN_EGG)
                    .add(Items.BLAZE_SPAWN_EGG)
                    .add(Items.BOGGED_SPAWN_EGG)
                    .add(Items.BREEZE_SPAWN_EGG)
                    .add(Items.CAMEL_SPAWN_EGG)
                    .add(Items.CAT_SPAWN_EGG)
                    .add(Items.CAVE_SPIDER_SPAWN_EGG)
                    .add(Items.CHICKEN_SPAWN_EGG)
                    .add(Items.COD_SPAWN_EGG)
                    .add(Items.COW_SPAWN_EGG)
                    .add(Items.CREAKING_SPAWN_EGG)
                    .add(Items.CREEPER_SPAWN_EGG)
                    .add(Items.DOLPHIN_SPAWN_EGG)
                    .add(Items.DONKEY_SPAWN_EGG)
                    .add(Items.DROWNED_SPAWN_EGG)
                    .add(Items.ELDER_GUARDIAN_SPAWN_EGG)
                    .add(Items.ENDER_DRAGON_SPAWN_EGG)
                    .add(Items.ENDERMAN_SPAWN_EGG)
                    .add(Items.ENDERMITE_SPAWN_EGG)
                    .add(Items.EVOKER_SPAWN_EGG)
                    .add(Items.FOX_SPAWN_EGG)
                    .add(Items.FROG_SPAWN_EGG)
                    .add(Items.GHAST_SPAWN_EGG)
                    .add(Items.GLOW_SQUID_SPAWN_EGG)
                    .add(Items.GOAT_SPAWN_EGG)
                    .add(Items.GUARDIAN_SPAWN_EGG)
                    .add(Items.HAPPY_GHAST_SPAWN_EGG)
                    .add(Items.HOGLIN_SPAWN_EGG)
                    .add(Items.HORSE_SPAWN_EGG)
                    .add(Items.HUSK_SPAWN_EGG)
                    .add(Items.IRON_GOLEM_SPAWN_EGG)
                    .add(Items.LLAMA_SPAWN_EGG)
                    .add(Items.MAGMA_CUBE_SPAWN_EGG)
                    .add(Items.MOOSHROOM_SPAWN_EGG)
                    .add(Items.MULE_SPAWN_EGG)
                    .add(Items.OCELOT_SPAWN_EGG)
                    .add(Items.PANDA_SPAWN_EGG)
                    .add(Items.PARROT_SPAWN_EGG)
                    .add(Items.PHANTOM_SPAWN_EGG)
                    .add(Items.PIG_SPAWN_EGG)
                    .add(Items.PIGLIN_BRUTE_SPAWN_EGG)
                    .add(Items.PIGLIN_SPAWN_EGG)
                    .add(Items.PILLAGER_SPAWN_EGG)
                    .add(Items.POLAR_BEAR_SPAWN_EGG)
                    .add(Items.PUFFERFISH_SPAWN_EGG)
                    .add(Items.RABBIT_SPAWN_EGG)
                    .add(Items.RAVAGER_SPAWN_EGG)
                    .add(Items.SALMON_SPAWN_EGG)
                    .add(Items.SHEEP_SPAWN_EGG)
                    .add(Items.SHULKER_SPAWN_EGG)
                    .add(Items.SILVERFISH_SPAWN_EGG)
                    .add(Items.SKELETON_HORSE_SPAWN_EGG)
                    .add(Items.SKELETON_SPAWN_EGG)
                    .add(Items.SLIME_SPAWN_EGG)
                    .add(Items.SNIFFER_SPAWN_EGG)
                    .add(Items.SNOW_GOLEM_SPAWN_EGG)
                    .add(Items.SPIDER_SPAWN_EGG)
                    .add(Items.SQUID_SPAWN_EGG)
                    .add(Items.STRAY_SPAWN_EGG)
                    .add(Items.STRIDER_SPAWN_EGG)
                    .add(Items.TADPOLE_SPAWN_EGG)
                    .add(Items.TRADER_LLAMA_SPAWN_EGG)
                    .add(Items.TROPICAL_FISH_SPAWN_EGG)
                    .add(Items.TURTLE_SPAWN_EGG)
                    .add(Items.VEX_SPAWN_EGG)
                    .add(Items.VILLAGER_SPAWN_EGG)
                    .add(Items.VINDICATOR_SPAWN_EGG)
                    .add(Items.WANDERING_TRADER_SPAWN_EGG)
                    .add(Items.WARDEN_SPAWN_EGG)
                    .add(Items.WITCH_SPAWN_EGG)
                    .add(Items.WITHER_SKELETON_SPAWN_EGG)
                    .add(Items.WITHER_SPAWN_EGG)
                    .add(Items.WOLF_SPAWN_EGG)
                    .add(Items.ZOGLIN_SPAWN_EGG)
                    .add(Items.ZOMBIE_HORSE_SPAWN_EGG)
                    .add(Items.ZOMBIE_SPAWN_EGG)
                    .add(Items.ZOMBIE_VILLAGER_SPAWN_EGG)
                    .add(Items.ZOMBIFIED_PIGLIN_SPAWN_EGG)
                    .add(Items.END_ROD)
                    .add(Items.CHORUS_PLANT)
                    .add(Items.CHORUS_FLOWER)
                    .add(Items.PURPUR_BLOCK)
                    .add(Items.PURPUR_PILLAR)
                    .add(Items.PURPUR_STAIRS)
                    .add(Items.PURPUR_SLAB)
                    .add(Items.END_STONE)
                    .add(Items.END_STONE_BRICKS)
                    .add(Items.END_STONE_BRICK_STAIRS)
                    .add(Items.END_STONE_BRICK_SLAB)
                    .add(Items.END_STONE_BRICK_WALL)
                    .add(Items.DRAGON_EGG)
                    .add(Items.DRAGON_HEAD)
                    .add(Items.DRAGON_BREATH)
                    .add(Items.CHORUS_FRUIT)
                    .add(Items.POPPED_CHORUS_FRUIT)
                    .add(Items.SHULKER_SHELL)
                    .add(Items.ELYTRA)
                    .add(Items.BEDROCK)
                    .add(Items.COMMAND_BLOCK)
                    .add(Items.REPEATING_COMMAND_BLOCK)
                    .add(Items.CHAIN_COMMAND_BLOCK)
                    .add(Items.COMMAND_BLOCK_MINECART)
                    .add(Items.STRUCTURE_BLOCK)
                    .add(Items.STRUCTURE_VOID)
                    .add(Items.JIGSAW)
                    .add(Items.TEST_BLOCK)
                    .add(Items.TEST_INSTANCE_BLOCK)
                    .add(Items.BARRIER)
                    .add(Items.LIGHT)
                    .add(Items.DEBUG_STICK)
                    .add(Items.KNOWLEDGE_BOOK)
                    .add(Items.PETRIFIED_OAK_SLAB)
                    .add(Items.BUDDING_AMETHYST)
                    .add(Items.REINFORCED_DEEPSLATE)
                    .add(Items.END_PORTAL_FRAME)
                    .add(Items.SPAWNER)
                    .add(Items.TRIAL_SPAWNER)
                    .add(Items.VAULT)
                    .add(Items.INFESTED_STONE)
                    .add(Items.INFESTED_COBBLESTONE)
                    .add(Items.INFESTED_STONE_BRICKS)
                    .add(Items.INFESTED_MOSSY_STONE_BRICKS)
                    .add(Items.INFESTED_CRACKED_STONE_BRICKS)
                    .add(Items.INFESTED_CHISELED_STONE_BRICKS)
                    .add(Items.INFESTED_DEEPSLATE);

        }
    }
}
