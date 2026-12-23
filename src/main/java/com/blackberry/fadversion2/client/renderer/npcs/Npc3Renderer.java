package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc3Model;
import com.blackberry.fadversion2.entity.npcs.Npc3Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc3Renderer extends GeoEntityRenderer<Npc3Entity> {

    public Npc3Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc3Model());
    }
}
