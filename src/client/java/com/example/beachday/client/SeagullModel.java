package com.example.beachday.client;

import com.example.beachday.entity.Seagull;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class SeagullModel extends HierarchicalModel<Seagull> {
	private final ModelPart root;
	private final ModelPart head;
	private final ModelPart rightWing;
	private final ModelPart leftWing;
	private final ModelPart rightLeg;
	private final ModelPart leftLeg;

	public SeagullModel(ModelPart root) {
		this.root = root;
		this.head = root.getChild("head");
		this.rightWing = root.getChild("body").getChild("right_wing");
		this.leftWing = root.getChild("body").getChild("left_wing");
		this.rightLeg = root.getChild("right_leg");
		this.leftLeg = root.getChild("left_leg");
	}

	/** The shape. addBox is x, y, z, width, height, depth in pixels (16 = one block). Y points down. */
	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 8.0F),
				PartPose.offset(0.0F, 19.0F, 0.0F));
		body.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(12, 12).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 4.0F),
				PartPose.offsetAndRotation(0.0F, -1.5F, 4.0F, 0.15F, 0.0F, 0.0F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 12).addBox(-1.5F, -4.0F, -1.5F, 3.0F, 4.0F, 3.0F)
				.texOffs(26, 12).addBox(-0.5F, -2.5F, -4.5F, 1.0F, 1.0F, 3.0F),
				PartPose.offset(0.0F, 18.0F, -4.0F));
		body.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(24, 0).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 3.0F, 8.0F),
				PartPose.offset(-2.0F, -2.0F, -3.0F));
		body.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(42, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 8.0F),
				PartPose.offset(2.0F, -2.0F, -3.0F));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(34, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
				PartPose.offset(-1.0F, 21.0F, 0.0F));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(38, 12).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F),
				PartPose.offset(1.0F, 21.0F, 0.0F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	/** Runs every frame. Angles are in radians. */
	@Override
	public void setupAnim(Seagull entity, float limbSwing, float limbSwingAmount, float ageInTicks,
			float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.head.yRot = netHeadYaw * Mth.DEG_TO_RAD;
		this.head.xRot = headPitch * Mth.DEG_TO_RAD;

		if (entity.onGround()) {
			this.rightLeg.xRot = Mth.cos(limbSwing * 1.2F) * 1.2F * limbSwingAmount;
			this.leftLeg.xRot = -this.rightLeg.xRot;
		} else {
			// In the air: wings out and flapping, legs tucked back.
			float flap = 1.4F + Mth.sin(ageInTicks * 0.9F) * 0.6F;
			this.rightWing.zRot = flap;
			this.leftWing.zRot = -flap;
			this.rightLeg.xRot = 1.2F;
			this.leftLeg.xRot = 1.2F;
		}
	}
}
