package com.mod.mozaik.platform;

import com.mod.mozaik.Constants;
import com.mod.mozaik.client.model.block.mortar.MosaicStateModel;
import com.mod.mozaik.platform.services.IClientRegistryHelper;
import com.mod.mozaik.reg.ResourceSupplier;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class NeoForgeClientRegistryHelper implements IClientRegistryHelper {
	public static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, MapCodec<? extends ItemModel.Unbaked>> ITEM_MODEL_TYPES = DependentDeferredRegister.createDependent(ClientRegistries.ITEM_MODEL_TYPE, Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, MapCodec<? extends CustomUnbakedBlockStateModel>> BLOCK_STATE_MODEL_TYPES = DependentDeferredRegister.createDependent(NeoForgeClientRegistries.BLOCK_STATE_MODEL_TYPE.key(), Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, MapCodec<? extends ConditionalItemModelProperty>> CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES = DependentDeferredRegister.createDependent(ClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Constants.MOD_ID);

	@Override
	public <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void registerScreen(ResourceSupplier<MenuType<T>> type, MenuScreens.ScreenConstructor<T, U> constructor) {
		MENU_SCREENS.register(type.id().getPath(), () -> constructor);
	}

	@Override
	public <T extends ConditionalItemModelProperty> void registerItemModelPropertyType(Identifier identifier, MapCodec<T> type) {
		CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register(identifier.getPath(), () -> type);
	}

	@Override
	public <T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec) {
		ITEM_MODEL_TYPES.register(identifier.getPath(), () -> mapCodec);
	}

	public static <T extends CustomUnbakedBlockStateModel> void registerBlockModel(Identifier id, MapCodec<MosaicStateModel.Unbaked> codec) {
		BLOCK_STATE_MODEL_TYPES.register(id.getPath(), () -> codec);
	}
}
