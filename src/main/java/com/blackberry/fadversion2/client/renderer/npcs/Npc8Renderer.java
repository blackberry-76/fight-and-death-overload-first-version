package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc8Model;
import com.blackberry.fadversion2.entity.npcs.Npc8Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc8Renderer extends GeoEntityRenderer<Npc8Entity> {

    public Npc8Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc8Model());
    }
}
