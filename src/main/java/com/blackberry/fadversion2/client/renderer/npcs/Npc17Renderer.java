package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc17Model;
import com.blackberry.fadversion2.entity.npcs.Npc17Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc17Renderer extends GeoEntityRenderer<Npc17Entity> {

    public Npc17Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc17Model());
    }
}
