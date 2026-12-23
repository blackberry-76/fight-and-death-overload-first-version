package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc6Model;
import com.blackberry.fadversion2.entity.npcs.Npc6Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc6Renderer extends GeoEntityRenderer<Npc6Entity> {

    public Npc6Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc6Model());
    }
}
