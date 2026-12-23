package com.blackberry.fadversion2.client.renderer.npcs;

import com.blackberry.fadversion2.client.model.npcs.Npc20Model;
import com.blackberry.fadversion2.entity.npcs.Npc20Entity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class Npc20Renderer extends GeoEntityRenderer<Npc20Entity> {

    public Npc20Renderer(EntityRendererProvider.Context context) {
        super(context, new Npc20Model());
    }
}
