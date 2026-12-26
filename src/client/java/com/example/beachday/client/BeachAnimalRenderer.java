package com.example.beachday.client;

import com.example.beachday.BeachDay;
import com.example.beachday.entity.BeachAnimal;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/** Draws any of our animals with assets/beachday/textures/entity/NAME.png */
public class BeachAnimalRenderer<T extends BeachAnimal, M extends EntityModel<T>> extends MobRenderer<T, M> {
	private final ResourceLocation texture;

	public BeachAnimalRenderer(EntityRendererProvider.Context context, M model, float shadowRadius, String name) {
		super(context, model, shadowRadius);
		this.texture = BeachDay.id("textures/entity/" + name + ".png");
	}

	@Override
	public ResourceLocation getTextureLocation(T entity) {
		return this.texture;
	}

	@Override
	protected void scale(T entity, PoseStack poseStack, float partialTick) {
		if (entity.isBaby()) {
			poseStack.scale(0.5F, 0.5F, 0.5F);
		}
	}
}
