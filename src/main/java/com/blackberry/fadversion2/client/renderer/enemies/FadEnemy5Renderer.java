package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy5Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy5Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy5Renderer extends GeoEntityRenderer<FadEnemy5Entity> {

    public FadEnemy5Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy5Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy5Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy5Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
