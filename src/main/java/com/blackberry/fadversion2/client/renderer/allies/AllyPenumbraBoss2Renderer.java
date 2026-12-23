package com.blackberry.fadversion2.client.renderer.allies;

import com.blackberry.fadversion2.client.model.allies.AllyPenumbraBoss2Model;
import com.blackberry.fadversion2.entity.allies.AllyPenumbraBoss2Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AllyPenumbraBoss2Renderer extends GeoEntityRenderer<AllyPenumbraBoss2Entity> {

    public AllyPenumbraBoss2Renderer(EntityRendererProvider.Context context) {
        super(context, new AllyPenumbraBoss2Model());
    }

    @Override
    protected float getDeathMaxRotation(AllyPenumbraBoss2Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(AllyPenumbraBoss2Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
