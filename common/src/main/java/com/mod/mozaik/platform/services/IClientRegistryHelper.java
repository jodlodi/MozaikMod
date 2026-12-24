package com.mod.mozaik.platform.services;

import com.mod.mozaik.reg.ResourceSupplier;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.ConditionalItemModelProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface IClientRegistryHelper {

	<T extends AbstractContainerMenu, U extends Screen & MenuAccess<T>> void registerScreen(ResourceSupplier<MenuType<T>> type, MenuScreens.ScreenConstructor<T, U> constructor);

	<T extends ConditionalItemModelProperty> void registerItemModelPropertyType(Identifier identifier, MapCodec<T> type);

	<T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec);
}
