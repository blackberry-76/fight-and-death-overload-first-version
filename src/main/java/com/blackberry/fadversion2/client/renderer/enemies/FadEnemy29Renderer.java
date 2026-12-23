package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy29Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy29Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy29Renderer extends GeoEntityRenderer<FadEnemy29Entity> {

    public FadEnemy29Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy29Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy29Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy29Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
