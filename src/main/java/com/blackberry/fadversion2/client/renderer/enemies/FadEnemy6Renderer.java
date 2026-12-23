package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.FadEnemy6Model;
import com.blackberry.fadversion2.entity.enemies.FadEnemy6Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FadEnemy6Renderer extends GeoEntityRenderer<FadEnemy6Entity> {

    public FadEnemy6Renderer(EntityRendererProvider.Context context) {
        super(context, new FadEnemy6Model());
    }

    @Override
    protected float getDeathMaxRotation(FadEnemy6Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(FadEnemy6Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
