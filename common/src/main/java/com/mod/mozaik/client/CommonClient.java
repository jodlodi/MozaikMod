package com.mod.mozaik.client;

import com.mod.mozaik.Constants;
import com.mod.mozaik.client.screens.MortarScreen;
import com.mod.mozaik.items.ShardBagItem;
import com.mod.mozaik.platform.Services;
import com.mod.mozaik.reg.ModMenus;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class CommonClient {

	public static void init() {
		Services.CLIENT_REGISTRY.registerScreen(ModMenus.GLUE, MortarScreen::new);
		Services.CLIENT_REGISTRY.registerItemModelType(Constants.prefix("shard_bag/selected_item"), ShardBagSpecialRenderer.Unbaked.MAP_CODEC);
		Services.CLIENT_REGISTRY.registerItemModelPropertyType(Constants.prefix("shard_bag/has_selected_item"), ShardBagItem.ShardBagHasSelectedItem.MAP_CODEC);
	}
}
