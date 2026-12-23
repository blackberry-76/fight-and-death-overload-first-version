package com.blackberry.fadversion2.client.model.item;

import com.blackberry.fadversion2.item.IFadWeapon;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.model.GeoModel;

/**
 * 共用的武器 GeoModel，服務所有 Fad 系列武器（melee_weapon_1~10、
 * range_weapon_1~10，以及未來新增的武器），不需要每把武器各自寫一個 Model 類別。
 *
 * 資源路徑依 animatable 的 getWeaponId()（IFadWeapon 介面）動態組出：
 *   geo/item/<weaponId>.geo.json
 *   textures/item/<weaponId>.png
 *   animations/item/<weaponId>.animation.json
 *
 * 泛型邊界 <T extends Item & GeoAnimatable> 對應 GeckoLib 的
 * GeoItemRenderer<T extends Item & GeoAnimatable> 要求；實際使用時
 * 一律搭配同時實作 IFadWeapon 的武器類別（FadMeleeWeaponItem／FadRangeWeaponItem）。
 */
public class FadWeaponModel<T extends Item & GeoAnimatable> extends GeoModel<T> {

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2",
                "geo/item/" + weaponId(animatable) + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2",
                "textures/item/" + weaponId(animatable) + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath("blackberry_fadversion2",
                "animations/item/" + weaponId(animatable) + ".animation.json");
    }

    /**
     * GeoModel 預設回傳 RenderType.entityCutoutNoCull（二元 cutout，不支援漸層透明）。
     * 改用 entityTranslucent，讓武器貼圖的 alpha 通道能正確做透明度混合
     * （這是先前近戰武器貼圖顯示為實色不透明時的修正方式，這裡沿用同樣邏輯）。
     */
    @Override
    public RenderType getRenderType(T animatable, ResourceLocation texture) {
        return RenderType.entityTranslucent(texture);
    }

    private static String weaponId(Item animatable) {
        if (animatable instanceof IFadWeapon fadWeapon) {
            return fadWeapon.getWeaponId();
        }
        throw new IllegalStateException(
                "FadWeaponModel 只能用於實作 IFadWeapon 的武器，但收到: " + animatable.getClass());
    }
}
