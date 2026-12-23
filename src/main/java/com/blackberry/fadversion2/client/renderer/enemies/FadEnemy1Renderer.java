package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy1Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy1Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy1Renderer extends GeoEntityRenderer<FadEnemy1Entity> {

    public FadEnemy1Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy1Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy1Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy1Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
