package live.hisui.portalrandomizer;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Interaction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EndPortalFrameBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import net.minecraft.world.phys.AABB;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PortalRandomizer implements ModInitializer {
	public static final String MOD_ID = "portal-randomizer";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final float SQRT2OVER2 = (float) (Math.sqrt(2)/2.0f);
	public static final String PORTALLOCK_TAG = "end_portal_display_portallock";
	public static final TagKey<Item> INVALID = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(PortalRandomizer.MOD_ID, "invalid"));

	private static final Codec<BlockPos> KEY_CODEC = Codec.STRING.xmap(str -> BlockPos.of(Long.parseLong(str)), pos -> String.valueOf(pos.asLong()));

	private static final Codec<Map<BlockPos, ResourceLocation>> ATTACHMENT_CODEC = Codec.unboundedMap(KEY_CODEC, ResourceLocation.CODEC);
	public static final AttachmentType<Map<BlockPos, ResourceLocation>> PORTAL_FRAME_ITEM = AttachmentRegistry.createPersistent(
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "portal_frame_item"), ATTACHMENT_CODEC);

	public static List<BlockPos> poses = new ArrayList<>();



	@Override
	public void onInitialize() {

		UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
			if(world.isClientSide()) return InteractionResult.PASS;
			if(player.isCrouching() || player.isSpectator()) return InteractionResult.PASS;
			ItemStack stack = player.getItemInHand(hand);
			BlockPos hitPos = hitResult.getBlockPos();
			BlockState state = world.getBlockState(hitResult.getBlockPos());
			if(!state.is(Blocks.END_PORTAL_FRAME)) return InteractionResult.PASS;
			if(state.getValue(EndPortalFrameBlock.HAS_EYE)) return InteractionResult.PASS;

			try {
				Map<BlockPos, ResourceLocation> map = world.getChunk(hitPos).getAttachedOrThrow(PORTAL_FRAME_ITEM);
				ResourceLocation id = map.get(hitPos);
				if(id != null) {
					Holder<Item> item = BuiltInRegistries.ITEM.get(id).get();

					if(stack.is(item)) {
						BlockState state2 = state.setValue(EndPortalFrameBlock.HAS_EYE, true);
						world.setBlock(hitPos, state2, 2);
						List<Display.ItemDisplay> displays = world.getEntitiesOfClass(Display.ItemDisplay.class, new AABB(hitPos.getX(), hitPos.getY()+1, hitPos.getZ(), hitPos.getX() + 1, hitPos.getY() + 2, hitPos.getZ() + 1));
						for(Display.ItemDisplay display : displays) {
							display.discard();
						}
						List<Interaction> interactions = world.getEntitiesOfClass(Interaction.class, new AABB(hitPos.getX(), hitPos.getY()+1, hitPos.getZ(), hitPos.getX() + 1, hitPos.getY() + 2, hitPos.getZ() + 1));
						for(Interaction display : interactions) {
							display.discard();
						}
						world.updateNeighbourForOutputSignal(hitPos, Blocks.END_PORTAL_FRAME);
						stack.shrink(1);
						world.levelEvent(1503, hitPos, 0);
						BlockPattern.BlockPatternMatch blockPatternMatch = EndPortalFrameBlock.getOrCreatePortalShape().find(world, hitPos);
						if (blockPatternMatch != null) {
							BlockPos blockPos2 = blockPatternMatch.getFrontTopLeft().offset(-3, 0, -3);

							for (int i = 0; i < 3; i++) {
								for (int j = 0; j < 3; j++) {
									BlockPos blockPos3 = blockPos2.offset(i, 0, j);
									world.destroyBlock(blockPos3, true, null);
									world.setBlock(blockPos3, Blocks.END_PORTAL.defaultBlockState(), 2);
								}
							}

							world.globalLevelEvent(1038, blockPos2.offset(1, 0, 1), 0);
						}
						return InteractionResult.SUCCESS;
					}
				}
			} catch(Exception e) {
				return InteractionResult.PASS;
			}

            return InteractionResult.PASS;
        });
	}

}