package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy15Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy15Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy15Renderer extends GeoEntityRenderer<FadEnemy15Entity> {

    public FadEnemy15Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy15Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy15Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy15Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
