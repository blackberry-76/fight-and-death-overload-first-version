package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraNormalModel;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraNormalEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraNormalRenderer extends GeoEntityRenderer<AllyPenumbraNormalEntity> {

    public AllyPenumbraNormalRenderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraNormalModel());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraNormalEntity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraNormalEntity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
