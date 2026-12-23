package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy13Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy13Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy13Renderer extends GeoEntityRenderer<FadEnemy13Entity> {

    public FadEnemy13Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy13Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy13Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy13Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
