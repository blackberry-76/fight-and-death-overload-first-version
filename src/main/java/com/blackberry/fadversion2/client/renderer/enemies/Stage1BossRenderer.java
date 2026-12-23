package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.Stage1BossModel;
import com.blackberry.fadversion2.entity.enemies.Stage1BossEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import com.mojang.blaze3d.vertex.PoseStack;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Stage1BossRenderer extends GeoEntityRenderer<Stage1BossEntity> {

    public Stage1BossRenderer(EntityRendererProvider.Context context) {
        super(context, new Stage1BossModel());
    }

    @Override
    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack,
                                       Stage1BossEntity animatable, BakedGeoModel model, boolean isReRender,
                                       float partialTick, int packedLight, int packedOverlay) {
        super.scaleModelForRender(1.0f, 1.0f, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
    }

    @Override
    protected float getDeathMaxRotation(Stage1BossEntity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(Stage1BossEntity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}