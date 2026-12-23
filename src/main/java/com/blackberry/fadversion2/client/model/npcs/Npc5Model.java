package com.blackberry.fadversion2.client.model.npcs;

import com.blackberry.fadversion2.entity.npcs.Npc5Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Npc5Model extends GeoModel<Npc5Entity> {

    @Override
    public ResourceLocation getModelResource(Npc5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/npc_5.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Npc5Entity entity) {
        return switch (entity.getEmoteState()) {
            case 1 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5_e1.png");
            case 2 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5_e2.png");
            case 3 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5_e3.png");
            case 4 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5_e4.png");
            case 5 -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5_e5.png");
            default -> ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/entity/npc_5.png");
        };
    }

    @Override
    public ResourceLocation getAnimationResource(Npc5Entity entity) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/npc_5.animation.json");
    }
}
