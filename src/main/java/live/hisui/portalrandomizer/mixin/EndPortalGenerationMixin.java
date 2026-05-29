package live.hisui.portalrandomizer.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.math.Transformation;
import live.hisui.portalrandomizer.PortalRandomizer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.structures.StrongholdPieces;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.HashMap;
import java.util.Map;

@Mixin(StrongholdPieces.PortalRoom.class)
public abstract class EndPortalGenerationMixin extends StrongholdPieces.StrongholdPiece {

    protected EndPortalGenerationMixin(StructurePieceType structurePieceType, int i, BoundingBox boundingBox) {
        super(structurePieceType, i, boundingBox);
    }

    @Definition(id = "randomSource", local = @Local(type = RandomSource.class, argsOnly = true))
    @Definition(id = "nextFloat", method = "Lnet/minecraft/util/RandomSource;nextFloat()F")
    @Expression("randomSource.nextFloat() > 0.9")
    @ModifyExpressionValue(method = "postProcess", slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/world/level/block/Blocks;END_PORTAL_FRAME:Lnet/minecraft/world/level/block/Block;", opcode = Opcodes.GETSTATIC)),
            at = @At(value = "MIXINEXTRAS:EXPRESSION"))
    private boolean frameAlwaysEmpty(boolean original) {
        return false;
    }

    @WrapOperation(method = "postProcess", slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextFloat()F"), to = @At(value = "FIELD", target = "Lnet/minecraft/world/level/block/Blocks;END_PORTAL:Lnet/minecraft/world/level/block/Block;", opcode = Opcodes.GETSTATIC, ordinal = 0)),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/structure/structures/StrongholdPieces$PortalRoom;placeBlock(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/block/state/BlockState;IIILnet/minecraft/world/level/levelgen/structure/BoundingBox;)V"))
    private void randomizePortalFrame(StrongholdPieces.PortalRoom instance, WorldGenLevel worldGenLevel, BlockState blockState, int i, int j, int k, BoundingBox boundingBox, Operation<Void> original, WorldGenLevel worldGenLevel2, StructureManager structureManager, ChunkGenerator chunkGenerator, RandomSource randomSource, BoundingBox boundingBox2, ChunkPos chunkPos, BlockPos blockPos2){
        BlockPos blockPos = this.getWorldPos(i,j,k);
        if(chunkPos.equals(new ChunkPos(blockPos))){
//            PortalRandomizer.LOGGER.debug("BlockPos {} falls within chunk at {}", blockPos, chunkPos);
            ChunkAccess chunkAccess = worldGenLevel.getChunk(blockPos);
            Map<BlockPos, ResourceLocation> map = chunkAccess.getAttachedOrElse(PortalRandomizer.PORTAL_FRAME_ITEM, new HashMap<>());

            Holder<Item> holder;
            do {
                holder = BuiltInRegistries.ITEM.getRandom(RandomSource.create()).get();
            } while(holder.is(PortalRandomizer.INVALID));

            ResourceLocation itemId =
                    BuiltInRegistries.ITEM.getKey(holder.value());
            map.put(blockPos, itemId);
            chunkAccess.setAttached(PortalRandomizer.PORTAL_FRAME_ITEM, map);
//            PortalRandomizer.LOGGER.debug("Data attached to chunk ({}): {}", chunkPos, chunkAccess.getAttached(PortalRandomizer.PORTAL_FRAME_ITEM));
            var centered = blockPos.getCenter();
            var display = new Display.ItemDisplay(EntityType.ITEM_DISPLAY, worldGenLevel.getLevel());
            display.setPos(centered.x, blockPos.getY() + 1.8125, centered.z);
            display.setItemStack(new ItemStack(holder));
            display.setBillboardConstraints(Display.BillboardConstraints.FIXED);
            display.setItemTransform(ItemDisplayContext.FIXED);
            display.addTag(PortalRandomizer.PORTALLOCK_TAG);
            display.setTransformation(new Transformation(new Vector3f(0f, 0f, 0f),
                new Quaternionf(0, 0, 0, 1), new Vector3f(PortalRandomizer.SQRT2OVER2, PortalRandomizer.SQRT2OVER2, PortalRandomizer.SQRT2OVER2), new Quaternionf(0f, 0f, 0f, 1f)));
            worldGenLevel.getLevel().addFreshEntity(display);
            var interaction = new Interaction(EntityType.INTERACTION, worldGenLevel.getLevel());
            interaction.setPos(centered.x, blockPos.getY() + 1.6125, centered.z);
            interaction.setCustomName(holder.value().getName());
            interaction.setWidth(0.4f);
            interaction.setHeight(0.4f);
            interaction.setResponse(false);
            worldGenLevel.getLevel().addFreshEntity(interaction);

        }
        original.call(instance,worldGenLevel,blockState,i,j,k,boundingBox);
    }
}
