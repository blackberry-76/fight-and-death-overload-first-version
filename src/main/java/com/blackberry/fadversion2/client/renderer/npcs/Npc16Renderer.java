package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc16Model;
import com.blackberry.fadversion2.entity.npcs.Npc16Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc16Renderer extends GeoEntityRenderer<Npc16Entity> {

    public Npc16Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc16Model());
    }
}
