package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy23Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy23Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy23Renderer extends GeoEntityRenderer<FadEnemy23Entity> {

    public FadEnemy23Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy23Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy23Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy23Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
