package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc18Model;
import com.blackberry.fadversion2.entity.npcs.Npc18Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc18Renderer extends GeoEntityRenderer<Npc18Entity> {

    public Npc18Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc18Model());
    }
}
