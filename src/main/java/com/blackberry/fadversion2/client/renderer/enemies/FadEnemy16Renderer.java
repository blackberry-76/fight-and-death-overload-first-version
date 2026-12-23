package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy16Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy16Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy16Renderer extends GeoEntityRenderer<FadEnemy16Entity> {

    public FadEnemy16Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy16Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy16Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy16Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
