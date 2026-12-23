package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy28Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy28Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy28Renderer extends GeoEntityRenderer<FadEnemy28Entity> {

    public FadEnemy28Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy28Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy28Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy28Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
