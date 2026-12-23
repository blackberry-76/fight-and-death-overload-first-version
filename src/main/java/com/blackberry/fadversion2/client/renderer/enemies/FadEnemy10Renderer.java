package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy10Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy10Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy10Renderer extends GeoEntityRenderer<FadEnemy10Entity> {

    public FadEnemy10Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy10Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy10Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy10Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
