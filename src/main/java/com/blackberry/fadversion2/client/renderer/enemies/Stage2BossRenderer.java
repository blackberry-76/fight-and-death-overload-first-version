package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.Stage2BossModel;
import com.blackberry.fadversion2.entity.enemies.Stage2BossEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Stage2BossRenderer extends GeoEntityRenderer<Stage2BossEntity> {

    public Stage2BossRenderer(EntityRendererProvider.Context context) {
        super(context, new Stage2BossModel());
    }

    @Override
    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack,
                                       Stage2BossEntity animatable, BakedGeoModel model, boolean isReRender,
                                       float partialTick, int packedLight, int packedOverlay) {
        super.scaleModelForRender(1.0f, 1.0f, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
    }

    @Override
    protected float getDeathMaxRotation(Stage2BossEntity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(Stage2BossEntity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}