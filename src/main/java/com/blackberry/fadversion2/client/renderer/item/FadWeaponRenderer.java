package com.blackberry.fadversion2.client.renderer.item;

import com.blackberry.fadversion2.client.model.item.FadWeaponModel;
import net.minecraft.world.item.Item;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoItemRenderer;

/**
 * 共用的武器 renderer，服務所有 Fad 系列武器（melee_weapon_1~10、
 * range_weapon_1~10）。實際要畫哪個模型由 FadWeaponModel 依
 * IFadWeapon.getWeaponId() 動態決定，這個 renderer 本身不綁定任何特定武器。
 *
 * 泛型邊界對應 GeckoLib 要求：GeoItemRenderer<T extends Item & GeoAnimatable>
 */
public class FadWeaponRenderer<T extends Item & GeoAnimatable> extends GeoItemRenderer<T> {

    public FadWeaponRenderer() {
        super(new FadWeaponModel<>());
    }
}
