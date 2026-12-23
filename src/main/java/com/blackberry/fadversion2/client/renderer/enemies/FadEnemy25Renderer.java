package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy25Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy25Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy25Renderer extends GeoEntityRenderer<FadEnemy25Entity> {

    public FadEnemy25Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy25Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy25Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy25Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
