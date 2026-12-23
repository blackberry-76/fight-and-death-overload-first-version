package com.blackberry.fadversion2;

import com.blackberry.fadversion2.client.keys.FadKeyConfig;
import com.blackberry.fadversion2.client.keys.FadKeyHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

// Bus.MOD + Dist.CLIENT → 這個 class 只在 client 端被載入
@EventBusSubscriber(modid = BlackberryFadversion2.MOD_ID,
                    bus = EventBusSubscriber.Bus.MOD,
                    value = Dist.CLIENT)
public class FadClientModSetup {

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        FadKeyHandler.registerKeys(event);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // 啟動時載入設定
        FadKeyConfig.load();
    }
}
