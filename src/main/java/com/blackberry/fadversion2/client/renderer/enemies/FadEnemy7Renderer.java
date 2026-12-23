package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy7Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy7Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy7Renderer extends GeoEntityRenderer<FadEnemy7Entity> {

    public FadEnemy7Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy7Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy7Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy7Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
