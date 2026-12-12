/*
 * Copyright © 2026 LambdAurora <email@lambdaurora.dev>
 *
 * This file is part of Aurora's Lanterns.
 *
 * Licensed under the Lambda License. For more information,
 * see the LICENSE file.
 */

package dev.lambdaurora.auroraslanterns.client.mixin;

import dev.lambdaurora.auroraslanterns.AurorasLanternsRegistry;
import dev.lambdaurora.auroraslanterns.client.renderer.WallLanternBlockEntityRenderer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.WritableRegistry;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(BlockEntityRenderers.class)
public class BlockEntityRenderersMixin {
	@Shadow
	public static <T extends BlockEntity, S extends BlockEntityRenderState> void register(WritableRegistry<BlockEntityRendererProvider<?, ?>> registry, BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> renderer) {throw new UnsupportedOperationException("Implemented via mixin");}

	@Inject(method = "bootstrap", at = @At("RETURN"))
	private static void auroraslanterns$onBootstrap(WritableRegistry<BlockEntityRendererProvider<?, ?>> registry, CallbackInfo ci) {
		register(registry, AurorasLanternsRegistry.WALL_LANTERN_BLOCK_ENTITY_TYPE, WallLanternBlockEntityRenderer::new);
	}
}
