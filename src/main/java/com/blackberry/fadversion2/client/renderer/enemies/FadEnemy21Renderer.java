package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy21Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy21Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy21Renderer extends GeoEntityRenderer<FadEnemy21Entity> {

    public FadEnemy21Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy21Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy21Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy21Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
