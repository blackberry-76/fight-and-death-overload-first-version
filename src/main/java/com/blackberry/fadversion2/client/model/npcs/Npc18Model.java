package com.blackberry.fadversion2.client.model.npcs;

import com.blackberry.fadversion2.entity.npcs.Npc18Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Npc18Model extends GeoModel<Npc18Entity> {

    @Override
    public ResourceLocation getModelResource(Npc18Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/npc_18.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Npc18Entity entity) {
        return switch (entity.getEmoteState()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18_e1.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18_e2.png");
            case 3 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18_e3.png");
            case 4 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18_e4.png");
            case 5 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18_e5.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_18.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Npc18Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/npc_18.animation.json");
    }
}
