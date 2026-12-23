package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy11Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy11Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy11Renderer extends GeoEntityRenderer<FadEnemy11Entity> {

    public FadEnemy11Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy11Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy11Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy11Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
