package com.blackberry.fadversion2.registry;

import com.blackberry.fadversion2.BlackberryFadversion2;
import com.blackberry.fadversion2.item.FadAccessoryItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 飾品（Curios）道具註冊。
 *
 * 每個槽位各自對應獨立的物品 ID，格式：fad_acc_<slot>_<index>
 * 例如：fad_acc_ring_1、fad_acc_necklace_1 ...
 *
 * 【重要】此專案 NeoForge 版本為 1.21.1。Item.Properties#overrideModel
 * 是 1.21.2 才新增的 API，1.21.1 沒有這個方法，物品模型路徑
 * 只能靠「跟物品 registry name 同名」的固定規則對應，無法自訂子資料夾。
 * 所以模型檔案必須攤平放在：
 *   assets/blackberry_fadversion2/models/item/fad_acc_<slot>_<index>.json
 * 不能放進 models/item/fad_acc/ 子資料夾。
 * （檔名本身用 fad_acc_ 前綴已經足夠達成「一眼看出是飾品」的分類效果，
 *  只是資料夾層級沒辦法真的分下去。）
 *
 * 貼圖不受此限制，貼圖路徑是 model json 裡自己指定的字串，
 * 所以貼圖依然可以放在 textures/item/fad_acc/ 子資料夾整理。
 *
 * 能不能穿進對應 curios 槽位，是由
 * data/curios/tags/item/<slotId>.json 決定（需自己在 resources 補上），
 * 這裡註冊出來的物品本身不會自動能穿。
 */
public class CurioItemRegistry {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(BlackberryFadversion2.MOD_ID);

    /** key 為完整物品 id（例如 "fad_acc_ring_1"），value 為對應的 DeferredHolder。 */
    public static final Map<String, DeferredHolder<Item, FadAccessoryItem>> ACCESSORIES = new LinkedHashMap<>();

    static {
        // 依你伺服器現有槽位清單只列出「含 curios」的槽位，
        // 每個槽位先各註冊 1 個，之後要多個變體（不同特效/外觀）直接把數字往上加即可。
        registerAccessory("ring", 1);
        registerAccessory("necklace", 1);
        registerAccessory("bracelet", 1);
        registerAccessory("belt", 1);
        registerAccessory("back", 1);
        registerAccessory("body", 1);
        registerAccessory("head", 1);
        registerAccessory("curio", 1);
    }

    private static void registerAccessory(String slot, int index) {
        String id = "fad_acc_" + slot + "_" + index;
        ACCESSORIES.put(id, ITEMS.register(id,
                () -> new FadAccessoryItem(new Item.Properties(), slot, id)));
    }

    /** 依槽位名稱 + 編號取用飾品（例如 accessory("ring", 1)）。 */
    public static DeferredHolder<Item, FadAccessoryItem> accessory(String slot, int index) {
        return ACCESSORIES.get("fad_acc_" + slot + "_" + index);
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
