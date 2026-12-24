package com.mod.mozaik.platform;

import com.mod.mozaik.platform.services.IClientRegistryHelper;
import com.mod.mozaik.reg.ResourceSupplier;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class FabricClientRegistryHelper implements IClientRegistryHelper {

	@Override
	public <T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void registerScreen(ResourceSupplier<MenuType<T>> type, MenuScreens.ScreenConstructor<T, U> constructor) {
		Registry.register(BuiltInClientRegistries.MENU_SCREEN, type.id(), constructor);
	}

	@Override
	public <T extends ConditionalItemModelProperty> void registerItemModelPropertyType(Identifier identifier, MapCodec<T> type) {
		Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, identifier, type);
	}

	@Override
	public <T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec) {
		Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, identifier, mapCodec);
	}
}
