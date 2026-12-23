package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc1Model;
import com.blackberry.fadversion2.entity.npcs.Npc1Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc1Renderer extends GeoEntityRenderer<Npc1Entity> {

    public Npc1Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc1Model());
    }
}
