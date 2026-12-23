package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy12Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy12Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy12Renderer extends GeoEntityRenderer<FadEnemy12Entity> {

    public FadEnemy12Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy12Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy12Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy12Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
