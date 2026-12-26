package com.example.beachday.client;

import com.example.beachday.BeachDay;
import com.example.beachday.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;

/** Everything about how the mod looks. Dedicated servers never load this. */
public class BeachDayClient implements ClientModInitializer {
	public static final ModelLayerLocation CRAB = new ModelLayerLocation(BeachDay.id("crab"), "main");
	public static final ModelLayerLocation SEAGULL = new ModelLayerLocation(BeachDay.id("seagull"), "main");
	public static final ModelLayerLocation SEAL = new ModelLayerLocation(BeachDay.id("seal"), "main");

	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(CRAB, CrabModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(SEAGULL, SeagullModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(SEAL, SealModel::createBodyLayer);

		EntityRendererRegistry.register(ModEntities.CRAB, context -> new BeachAnimalRenderer<>(
				context, new CrabModel(context.bakeLayer(CRAB)), 0.35F, "crab"));
		EntityRendererRegistry.register(ModEntities.SEAGULL, context -> new BeachAnimalRenderer<>(
				context, new SeagullModel(context.bakeLayer(SEAGULL)), 0.25F, "seagull"));
		EntityRendererRegistry.register(ModEntities.SEAL, context -> new BeachAnimalRenderer<>(
				context, new SealModel(context.bakeLayer(SEAL)), 0.5F, "seal"));
	}
}
