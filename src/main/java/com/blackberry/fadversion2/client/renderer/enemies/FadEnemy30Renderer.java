package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy30Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy30Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy30Renderer extends GeoEntityRenderer<FadEnemy30Entity> {

    public FadEnemy30Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy30Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy30Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy30Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
