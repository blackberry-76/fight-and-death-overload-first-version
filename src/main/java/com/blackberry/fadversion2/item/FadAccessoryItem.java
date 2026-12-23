package com.blackberry.fadversion2.item;

import net.minecraft.world.item.Item;

/**
 * 通用飾品道具（給 Curios 用）。
 *
 * 純原版 Item，沒有任何特殊行為——攻擊力等屬性完全交給
 * give 指令的 curios:attribute_modifiers component 處理，
 * 這個 class 只負責「存在」，讓每個槽位對應到獨立的物品 ID。
 *
 * accessorySlot 只是拿來記錄這個物品邏輯上對應哪個 curios 槽位
 * （例如 "ring"、"necklace"、"bracelet"），純粹方便你在其他地方
 * （例如 tooltip、指令、除錯）快速查詢用，不會影響能否穿戴——
 * 能不能穿戴仍然是由 data/curios/tags/item/<slotId>.json 決定。
 */
public class FadAccessoryItem extends Item {

    private final String accessorySlot;
    private final String accessoryId;

    public FadAccessoryItem(Properties properties, String accessorySlot, String accessoryId) {
        super(properties);
        this.accessorySlot = accessorySlot;
        this.accessoryId = accessoryId;
    }

    public String getAccessorySlot() {
        return accessorySlot;
    }

    public String getAccessoryId() {
        return accessoryId;
    }
}
