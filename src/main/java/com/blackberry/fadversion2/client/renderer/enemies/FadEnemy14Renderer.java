package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy14Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy14Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy14Renderer extends GeoEntityRenderer<FadEnemy14Entity> {

    public FadEnemy14Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy14Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy14Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy14Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
