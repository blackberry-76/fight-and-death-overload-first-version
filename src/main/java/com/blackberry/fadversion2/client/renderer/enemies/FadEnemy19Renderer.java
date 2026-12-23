package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy19Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy19Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy19Renderer extends GeoEntityRenderer<FadEnemy19Entity> {

    public FadEnemy19Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy19Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy19Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy19Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
