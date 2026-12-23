package com.blackberry.fadversion2.registry;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.item.FadMeleeWeaponItem;
import com.blackberry.fadversion2.item.FadRangeWeaponItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;

public class ItemRegistry {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(BlackberryFadversion2.MOD_ID);

    /** melee_weapon_1 ~ melee_weapon_10，全部使用同一個 FadMeleeWeaponItem 類別，
     *  只是各自的 weaponId 不同，對應各自獨立的 geo/texture/animation 資源。
     *  Tier 目前統一沿用 Tiers.IRON，之後如需要不同傷害/耐久可個別調整。 */
    public static final Map<String, DeferredHolder<Item, FadMeleeWeaponItem>> MELEE_WEAPONS = new LinkedHashMap<>();

    /** range_weapon_1 ~ range_weapon_10，全部使用同一個 FadRangeWeaponItem 類別。 */
    public static final Map<String, DeferredHolder<Item, FadRangeWeaponItem>> RANGE_WEAPONS = new LinkedHashMap<>();

    static {
        for (int i = 1; i <= 10; i++) {
            String id = "melee_weapon_" + i;
            MELEE_WEAPONS.put(id, ITEMS.register(id,
                    () -> new FadMeleeWeaponItem(Tiers.IRON, new Item.Properties(), id)));
        }

        for (int i = 1; i <= 10; i++) {
            String id = "range_weapon_" + i;
            RANGE_WEAPONS.put(id, ITEMS.register(id,
                    () -> new FadRangeWeaponItem(new Item.Properties(), id)));
        }
    }

    /** 依編號取用單一近戰武器（1~10）。 */
    public static DeferredHolder<Item, FadMeleeWeaponItem> meleeWeapon(int index) {
        return MELEE_WEAPONS.get("melee_weapon_" + index);
    }

    /** 依編號取用單一遠程武器（1~10）。 */
    public static DeferredHolder<Item, FadRangeWeaponItem> rangeWeapon(int index) {
        return RANGE_WEAPONS.get("range_weapon_" + index);
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
