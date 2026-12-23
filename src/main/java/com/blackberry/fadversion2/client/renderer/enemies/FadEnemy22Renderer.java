package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy22Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy22Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy22Renderer extends GeoEntityRenderer<FadEnemy22Entity> {

    public FadEnemy22Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy22Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy22Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy22Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
