package com.example.beachday.client;

import com.example.beachday.entity.Crab;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

public class CrabModel extends HierarchicalModel<Crab> {
	private final ModelPart root;
	private final ModelPart main;
	private final ModelPart rightClaw;
	private final ModelPart leftClaw;
	private final ModelPart rightLeg1;
	private final ModelPart leftLeg1;
	private final ModelPart rightLeg2;
	private final ModelPart leftLeg2;
	private final ModelPart rightLeg3;
	private final ModelPart leftLeg3;

	public CrabModel(ModelPart root) {
		this.root = root;
		this.main = root.getChild("main");
		this.rightClaw = root.getChild("main").getChild("body").getChild("right_claw");
		this.leftClaw = root.getChild("main").getChild("body").getChild("left_claw");
		this.rightLeg1 = root.getChild("main").getChild("body").getChild("right_leg_1");
		this.leftLeg1 = root.getChild("main").getChild("body").getChild("left_leg_1");
		this.rightLeg2 = root.getChild("main").getChild("body").getChild("right_leg_2");
		this.leftLeg2 = root.getChild("main").getChild("body").getChild("left_leg_2");
		this.rightLeg3 = root.getChild("main").getChild("body").getChild("right_leg_3");
		this.leftLeg3 = root.getChild("main").getChild("body").getChild("left_leg_3");
	}

	/** The shape. addBox is x, y, z, width, height, depth in pixels (16 = one block). Y points down. */
	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition main = root.addOrReplaceChild("main", CubeListBuilder.create(),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		PartDefinition body = main.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4.0F, -2.0F, -3.0F, 8.0F, 4.0F, 6.0F),
				PartPose.offset(0.0F, -4.0F, 0.0F));
		body.addOrReplaceChild("right_eye", CubeListBuilder.create()
				.texOffs(8, 10).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
				PartPose.offset(-2.0F, -2.0F, -2.0F));
		body.addOrReplaceChild("left_eye", CubeListBuilder.create()
				.texOffs(12, 10).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F),
				PartPose.offset(2.0F, -2.0F, -2.0F));
		body.addOrReplaceChild("right_claw", CubeListBuilder.create()
				.texOffs(52, 0).addBox(-1.5F, -0.5F, -2.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(28, 0).addBox(-2.0F, -1.5F, -5.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(-4.0F, 0.0F, -3.0F, 0.0F, -0.3F, 0.0F));
		body.addOrReplaceChild("left_claw", CubeListBuilder.create()
				.texOffs(0, 10).addBox(-0.5F, -0.5F, -2.0F, 2.0F, 2.0F, 2.0F)
				.texOffs(40, 0).addBox(-1.0F, -1.5F, -5.0F, 3.0F, 3.0F, 3.0F),
				PartPose.offsetAndRotation(4.0F, 0.0F, -3.0F, 0.0F, 0.3F, 0.0F));
		body.addOrReplaceChild("right_leg_1", CubeListBuilder.create()
				.texOffs(16, 10).addBox(-4.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(-3.5F, 1.0F, -2.0F, 0.0F, 0.0F, -0.6F));
		body.addOrReplaceChild("left_leg_1", CubeListBuilder.create()
				.texOffs(26, 10).addBox(0.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(3.5F, 1.0F, -2.0F, 0.0F, 0.0F, 0.6F));
		body.addOrReplaceChild("right_leg_2", CubeListBuilder.create()
				.texOffs(36, 10).addBox(-4.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(-3.5F, 1.0F, 0.0F, 0.0F, 0.0F, -0.6F));
		body.addOrReplaceChild("left_leg_2", CubeListBuilder.create()
				.texOffs(46, 10).addBox(0.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(3.5F, 1.0F, 0.0F, 0.0F, 0.0F, 0.6F));
		body.addOrReplaceChild("right_leg_3", CubeListBuilder.create()
				.texOffs(0, 14).addBox(-4.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(-3.5F, 1.0F, 2.0F, 0.0F, 0.0F, -0.6F));
		body.addOrReplaceChild("left_leg_3", CubeListBuilder.create()
				.texOffs(10, 14).addBox(0.0F, 0.0F, -0.5F, 4.0F, 1.0F, 1.0F),
				PartPose.offsetAndRotation(3.5F, 1.0F, 2.0F, 0.0F, 0.0F, 0.6F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	/** Runs every frame. Angles are in radians. */
	@Override
	public void setupAnim(Crab entity, float limbSwing, float limbSwingAmount, float ageInTicks,
			float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		// Turn the whole crab a quarter turn while it moves, so it scuttles sideways.
		this.main.yRot = Math.min(limbSwingAmount * 3.0F, 1.0F) * Mth.HALF_PI;

		float step = Mth.cos(limbSwing * 1.6F) * 0.5F * limbSwingAmount;
		this.rightLeg1.zRot += step;
		this.rightLeg2.zRot -= step;
		this.rightLeg3.zRot += step;
		this.leftLeg1.zRot += step;
		this.leftLeg2.zRot -= step;
		this.leftLeg3.zRot += step;

		float wave = Mth.sin(ageInTicks * 0.1F) * 0.12F;
		this.rightClaw.xRot = wave;
		this.leftClaw.xRot = -wave;
	}
}
