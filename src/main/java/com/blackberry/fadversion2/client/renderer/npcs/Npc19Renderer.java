package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc19Model;
import com.blackberry.fadversion2.entity.npcs.Npc19Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc19Renderer extends GeoEntityRenderer<Npc19Entity> {

    public Npc19Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc19Model());
    }
}
