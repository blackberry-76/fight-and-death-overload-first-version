package com.blackberry.fadversion2.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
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
 * 遠程武器：繼承一般 Item（不需要 SwordItem 那套近戰傷害/掃擊邏輯）。
 * 冷卻邏輯這裡固定為 0（不擋），由使用者自訂 datapack 控制射擊節奏；
 * 觸發動畫、計分板 fad_item_use +1 的行為跟近戰武器完全一致，走同一套
 * FadWeaponBehavior 共用邏輯。
 *
 * range_weapon_1~10 全部用這同一個 Java 類別建構，只是各自傳入不同的
 * weaponId，對應各自獨立的 geo/texture/animation 資源檔。
 *
 * 目前僅處理「動畫 + 計分板」這層外殼，不含實際投射物/子彈發射邏輯——
 * 如需要，之後可在 use() 觸發成功的分支內加上發射投射物的程式碼。
 */
public class FadRangeWeaponItem extends Item implements GeoItem, IFadWeapon {

    private final String weaponId;
    private final AnimatableInstanceCache animatableCache = GeckoLibUtil.createInstanceCache(this);

    /**
     * @param properties Item.Properties
     * @param weaponId   資源識別字串，例如 "range_weapon_1"
     */
    public FadRangeWeaponItem(Properties properties, String weaponId) {
        super(properties);
        this.weaponId = weaponId;
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public String getWeaponId() {
        return weaponId;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        // 冷卻長度改為讀取 FadWeaponBehavior 共用的全域設定（跟近戰武器共用同一個
        // /fad cooldown 數值），不再固定傳 0。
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
        consumer.accept(FadWeaponBehavior.createRenderProvider(FadRangeWeaponItem.class));
    }

    @Override
    public void initializeClient(Consumer<net.neoforged.neoforge.client.extensions.common.IClientItemExtensions> consumer) {
        FadWeaponBehavior.initializeClientArmPose(consumer);
    }
}
