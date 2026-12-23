package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy18Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy18Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy18Renderer extends GeoEntityRenderer<FadEnemy18Entity> {

    public FadEnemy18Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy18Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy18Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy18Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
