package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.Stage4BossModel;
import com.blackberry.fadversion2.entity.enemies.Stage4BossEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Stage4BossRenderer extends GeoEntityRenderer<Stage4BossEntity> {

    public Stage4BossRenderer(EntityRendererProvider.Context context) {
        super(context, new Stage4BossModel());
    }

    @Override
    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack,
                                       Stage4BossEntity animatable, BakedGeoModel model, boolean isReRender,
                                       float partialTick, int packedLight, int packedOverlay) {
        super.scaleModelForRender(1.0f, 1.0f, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
    }

    @Override
    protected float getDeathMaxRotation(Stage4BossEntity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(Stage4BossEntity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
