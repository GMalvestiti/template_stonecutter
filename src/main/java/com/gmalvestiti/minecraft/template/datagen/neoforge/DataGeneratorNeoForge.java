package com.gmalvestiti.minecraft.template.datagen.neoforge;

//? if neoforge && datagen {
/*import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import com.gmalvestiti.minecraft.template.TemplateCommon;
import com.gmalvestiti.minecraft.template.datagen.neoforge.provider.BiomeTagProviderNeoForge;
import com.gmalvestiti.minecraft.template.datagen.neoforge.provider.EnglishLanguageProviderNeoForge;
import com.gmalvestiti.minecraft.template.datagen.neoforge.provider.EntityTypeTagProviderNeoForge;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = TemplateCommon.MOD_ID)
public class DataGeneratorNeoForge {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();

        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        event.addProvider(new EnglishLanguageProviderNeoForge(output));
        event.addProvider(new EntityTypeTagProviderNeoForge(output, lookupProvider));
        event.addProvider(new BiomeTagProviderNeoForge(output, lookupProvider));
    }
}
*///?}
