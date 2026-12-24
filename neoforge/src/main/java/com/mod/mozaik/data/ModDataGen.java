package com.mod.mozaik.data;

import com.mod.mozaik.Constants;
import com.mod.mozaik.data.gen.*;
import com.mod.mozaik.data.gen.tag.ModBiomesTagGen;
import com.mod.mozaik.data.gen.tag.ModBlockTagGen;
import com.mod.mozaik.data.gen.tag.ModItemTagGen;
import com.mod.mozaik.structure.ModStructureSets;
import com.mod.mozaik.structure.ModStructures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.DatapackRegistryGatherer;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import org.jspecify.annotations.NullMarked;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@NullMarked
@ParametersAreNonnullByDefault
@EventBusSubscriber(modid = Constants.MOD_ID)
public class ModDataGen {

	@SubscribeEvent
	public static void gatherDataClient(GatherDataEvent.Client event) {
		event.addProvider(ModBlockTagGen::new);
		event.addProvider(ModItemTagGen::new);
		event.addProvider(ModBiomesTagGen::new);

		event.addProvider(AtlasGen::new);
		event.addProvider(ModelGen::new);
		event.addProvider(SoundGen::new);
		event.addProvider(ModLangGen::new);
	}

	@SubscribeEvent
	public static void gatherReg(GatherDataRegistryEntriesEvent event) {
		event.gatherFor(Constants.MOD_ID)
				.add(Registries.STRUCTURE, ModStructures::bootstrap)
				.add(Registries.STRUCTURE_SET, ModStructureSets::bootstrap)
				.add(Registries.LOOT_TABLE, ModLootGen::bootstrap)
				.add(Registries.ADVANCEMENT, ModAdvancementProvider::bootstrap)
				.recipe(ModRecipeProvider::new);
	}
}
