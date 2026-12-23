package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy27Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy27Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy27Renderer extends GeoEntityRenderer<FadEnemy27Entity> {

    public FadEnemy27Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy27Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy27Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy27Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
