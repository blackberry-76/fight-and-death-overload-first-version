package com.blackberry.fadversion2.client.model.item;

import com.blackberry.fadversion2.item.FadMeleeWeaponItem;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

/**
 * 需要對應的資源檔（自行以 Blockbench 製作，路徑需完全一致）：
 *   assets/blackberry_fadversion2/geo/item/fad_melee_weapon.geo.json
 *   assets/blackberry_fadversion2/textures/item/fad_melee_weapon.png
 *   assets/blackberry_fadversion2/animations/item/fad_melee_weapon.animation.json
 *     （animation 檔內需要有一個名為 "attack" 的動畫，對應 FadMeleeWeaponItem 觸發的 trigger）
 *
 * item 系列資源統一收在 geo/item、animations/item 底下，跟 entity（Boss 系列）分開，
 * 這只是路徑字串，不需要 Blockbench 做任何額外設定，純粹對應你檔案系統的實際擺放位置。
 */
public class FadMeleeWeaponModel extends GeoModel<FadMeleeWeaponItem> {

    @Override
    public ResourceLocation getModelResource(FadMeleeWeaponItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "geo/item/fad_melee_weapon.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FadMeleeWeaponItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "textures/item/fad_melee_weapon.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FadMeleeWeaponItem animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2", "animations/item/fad_melee_weapon.animation.json");
    }

    /**
     * GeoModel 預設回傳 RenderType.entityCutoutNoCull（二元 cutout，只認全透明/全不透明，
     * 不支援漸層混合），這是先前貼圖顯示為實色不透明的原因。
     * 改用 entityTranslucent，讓 PNG 的 alpha 通道能正確做透明度混合。
     */
    @Override
    public RenderType getRenderType(FadMeleeWeaponItem animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(texture);
    }
}
