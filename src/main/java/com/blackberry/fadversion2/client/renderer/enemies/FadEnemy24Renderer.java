package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy24Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy24Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy24Renderer extends GeoEntityRenderer<FadEnemy24Entity> {

    public FadEnemy24Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy24Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy24Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy24Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
