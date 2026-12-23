package com.blackberry.fadversion2.client.model.npcs;

import com.blackberry.fadversion2.entity.npcs.Npc9Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Npc9Model extends GeoModel<Npc9Entity> {

    @Override
    public ResourceLocation getModelResource(Npc9Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/npc_9.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Npc9Entity entity) {
        return switch (entity.getEmoteState()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9_e1.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9_e2.png");
            case 3 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9_e3.png");
            case 4 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9_e4.png");
            case 5 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9_e5.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_9.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Npc9Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/npc_9.animation.json");
    }
}
