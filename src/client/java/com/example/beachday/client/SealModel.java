package com.example.beachday.client;

import com.example.beachday.entity.Seal;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class SealModel extends HierarchicalModel<Seal> {
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart tail;
	private final ModelPart rightFlipper;
	private final ModelPart leftFlipper;

	public SealModel(ModelPart root) {
		this.root = root;
		this.head = root.getChild("head");
		this.tail = root.getChild("body").getChild("tail");
		this.rightFlipper = root.getChild("body").getChild("right_flipper");
		this.leftFlipper = root.getChild("body").getChild("left_flipper");
	}

	/** The shape. addBox is x, y, z, width, height, depth in pixels (16 = one block). Y points down. */
	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -3.0F, -7.0F, 8.0F, 7.0F, 12.0F),
				PartPose.offset(0.0F, 20.0F, 0.0F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(40, 0).addBox(-3.0F, -4.0F, -5.0F, 6.0F, 6.0F, 6.0F)
				.texOffs(48, 19).addBox(-2.0F, -1.0F, -7.0F, 4.0F, 3.0F, 2.0F),
				PartPose.offset(0.0F, 18.0F, -6.0F));
		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-3.0F, -2.0F, -1.0F, 6.0F, 5.0F, 5.0F),
				PartPose.offset(0.0F, 1.0F, 5.0F));
		tail.addOrReplaceChild("tail_fin", CubeListBuilder.create()
				.texOffs(22, 19).addBox(-4.0F, 0.0F, -1.0F, 8.0F, 1.0F, 5.0F),
				PartPose.offset(0.0F, 2.0F, 4.0F));
		body.addOrReplaceChild("right_flipper", CubeListBuilder.create()
				.texOffs(0, 29).addBox(-5.0F, 0.0F, -1.0F, 5.0F, 1.0F, 4.0F),
				PartPose.offsetAndRotation(-4.0F, 3.0F, -4.0F, 0.0F, 0.0F, -0.1F));
		body.addOrReplaceChild("left_flipper", CubeListBuilder.create()
				.texOffs(18, 29).addBox(0.0F, 0.0F, -1.0F, 5.0F, 1.0F, 4.0F),
				PartPose.offsetAndRotation(4.0F, 3.0F, -4.0F, 0.0F, 0.0F, 0.1F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	/** Runs every frame. Angles are in radians. */
	@Override
	public void setupAnim(Seal entity, float limbSwing, float limbSwingAmount, float ageInTicks,
			float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
		this.head.xRot = headPitch * Mth.DEG_TO_RAD;

		float swing = Mth.cos(limbSwing * 0.8F) * limbSwingAmount;
		this.rightFlipper.yRot = swing * 0.8F;
		this.leftFlipper.yRot = swing * 0.8F;
		this.tail.yRot = swing * 0.4F + Mth.sin(ageInTicks * 0.05F) * 0.06F;
	}
}
