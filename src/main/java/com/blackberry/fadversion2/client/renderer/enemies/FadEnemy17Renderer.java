package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy17Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy17Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy17Renderer extends GeoEntityRenderer<FadEnemy17Entity> {

    public FadEnemy17Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy17Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy17Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy17Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
