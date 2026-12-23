package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy3Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy3Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy3Renderer extends GeoEntityRenderer<FadEnemy3Entity> {

    public FadEnemy3Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy3Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy3Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy3Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
