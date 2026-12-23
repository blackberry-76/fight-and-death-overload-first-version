package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy26Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy26Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy26Renderer extends GeoEntityRenderer<FadEnemy26Entity> {

    public FadEnemy26Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy26Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy26Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy26Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
