package com.blackberry.fadversion2.item;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

/**
 * 近戰武器：繼承 SwordItem（保留原版揮砍傷害/掃擊行為），
 * 揮動動畫走 GeckoLib，冷卻/觸發/計分板等重複邏輯委派給 FadWeaponBehavior。
 *
 * 「一個類別服務多把武器」的參數化設計：melee_weapon_1~10 全部用這同一個
 * Java 類別建構，只是各自傳入不同的 weaponId，對應各自獨立的
 * geo/texture/animation 資源檔（見 ItemRegistry 的註冊處）。
 *
 * 若某把近戰武器需要跳脫共用渲染邏輯的特殊效果，另開一個獨立類別
 * （例如 SpecialMeleeWeaponItem，一樣繼承 SwordItem 並實作 GeoItem/IFadWeapon）
 * 自行覆寫 createGeoRenderer 等方法即可，不影響其他武器。
 */
public class FadMeleeWeaponItem extends SwordItem implements GeoItem, IFadWeapon {

    private final String weaponId;
    private final AnimatableInstanceCache animatableCache = GeckoLibUtil.createInstanceCache(this);

    /**
     * @param tier       武器 tier（決定傷害/耐久等數值）
     * @param properties Item.Properties
     * @param weaponId   資源識別字串，例如 "melee_weapon_1"
     */
    public FadMeleeWeaponItem(Tier tier, Properties properties, String weaponId) {
        super(tier, properties);
        this.weaponId = weaponId;
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public String getWeaponId() {
        return weaponId;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return FadWeaponBehavior.handleUse(this, level, player, hand);
    }

    // ── GeckoLib GeoItem 必要實作 ─────────────────────────────

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, FadWeaponBehavior::idlePredicate)
                .triggerableAnim("attack", RawAnimation.begin().thenPlay("attack")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return animatableCache;
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(FadWeaponBehavior.createRenderProvider(FadMeleeWeaponItem.class));
    }
}
