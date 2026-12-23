package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc14Model;
import com.blackberry.fadversion2.entity.npcs.Npc14Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc14Renderer extends GeoEntityRenderer<Npc14Entity> {

    public Npc14Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc14Model());
    }
}
