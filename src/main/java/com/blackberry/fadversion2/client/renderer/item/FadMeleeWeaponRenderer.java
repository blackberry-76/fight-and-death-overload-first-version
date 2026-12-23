package com.blackberry.fadversion2.client.renderer.item;

import com.blackberry.fadversion2.client.model.item.FadMeleeWeaponModel;
import com.blackberry.fadversion2.item.FadMeleeWeaponItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

/**
 * 本專案第一個 GeoItem renderer（先前的 GeoRenderer 範例，如 Boss1~5，
 * 都是 GeoEntityRenderer，建構子簽名不同，是 EntityRendererProvider.Context 版本）。
 *
 * 建構子簽名已對照 GeckoLib 原始碼核實：GeoItemRenderer(GeoModel<T> model)
 * 是官方提供的建構子（另有一個 GeoItemRenderer(I item) 的 defaulted 版本，
 * 但那個是用 item 的註冊 id 當預設檔名找資源，我們已經有明確的 Model 類別，
 * 所以用帶 GeoModel 參數的版本，跟 Boss 系列指定明確 geo/animation/texture
 * 路徑的做法一致）。
 */
public class FadMeleeWeaponRenderer extends GeoItemRenderer<FadMeleeWeaponItem> {

    public FadMeleeWeaponRenderer() {
        super(new FadMeleeWeaponModel());
    }
}
