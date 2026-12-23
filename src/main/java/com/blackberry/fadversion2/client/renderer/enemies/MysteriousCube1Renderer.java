package com.blackberry.fadversion2.client.renderer.enemies;

import com.blackberry.fadversion2.client.model.enemies.MysteriousCube1Model;
import com.blackberry.fadversion2.entity.enemies.MysteriousCube1Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class MysteriousCube1Renderer extends GeoEntityRenderer<MysteriousCube1Entity> {

    public MysteriousCube1Renderer(EntityRendererProvider.Context context) {
        super(context, new MysteriousCube1Model());
    }

    @Override
    protected float getDeathMaxRotation(MysteriousCube1Entity animatable) {
        return 0f;
    }

    @Override
    public int getPackedOverlay(MysteriousCube1Entity animatable, float u, float partialTick) {
        if (animatable.deathTime > 0) return OverlayTexture.NO_OVERLAY;
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(animatable.hurtTime > 0));
    }
}
