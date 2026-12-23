package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy4Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy4Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy4Renderer extends GeoEntityRenderer<FadEnemy4Entity> {

    public FadEnemy4Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy4Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy4Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy4Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
