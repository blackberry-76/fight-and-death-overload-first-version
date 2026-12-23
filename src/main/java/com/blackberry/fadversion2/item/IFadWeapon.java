package com.blackberry.fadversion2.item;

/**
 * 所有 Fad 系列武器（近戰／遠程）共通實作的介面。
 * getWeaponId() 用於 FadWeaponModel／FadWeaponRenderer 動態組出資源路徑，
 * 例如回傳 "melee_weapon_3" 時對應：
 *   geo/item/melee_weapon_3.geo.json
 *   textures/item/melee_weapon_3.png
 *   animations/item/melee_weapon_3.animation.json
 */
public interface IFadWeapon {
    String getWeaponId();
}
