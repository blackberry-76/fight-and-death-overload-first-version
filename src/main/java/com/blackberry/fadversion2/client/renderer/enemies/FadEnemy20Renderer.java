package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy20Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy20Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy20Renderer extends GeoEntityRenderer<FadEnemy20Entity> {

    public FadEnemy20Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy20Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy20Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy20Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
