package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy2Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy2Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy2Renderer extends GeoEntityRenderer<FadEnemy2Entity> {

    public FadEnemy2Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy2Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy2Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy2Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
