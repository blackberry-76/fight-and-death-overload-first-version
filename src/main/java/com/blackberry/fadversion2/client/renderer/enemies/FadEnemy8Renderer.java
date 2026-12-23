package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy8Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy8Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy8Renderer extends GeoEntityRenderer<FadEnemy8Entity> {

    public FadEnemy8Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy8Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy8Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy8Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
