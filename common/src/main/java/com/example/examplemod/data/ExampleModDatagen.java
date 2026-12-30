package com.example.examplemod.data;

import com.example.examplemod.ExampleMod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = ExampleMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ExampleModDatagen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        // Register client-side providers here (e.g., LanguageProvider, ModelProvider)
        // Example: event.createProvider(MyLanguageProvider::new);
    }
}
