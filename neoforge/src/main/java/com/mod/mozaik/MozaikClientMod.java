package com.mod.mozaik;

import com.mod.mozaik.client.CommonClient;
import com.mod.mozaik.client.model.block.mortar.MosaicStateModel;
import com.mod.mozaik.platform.NeoForgeClientRegistryHelper;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class MozaikClientMod {

    public MozaikClientMod(IEventBus bus, ModContainer container) {
        CommonClient.init();
        NeoForgeClientRegistryHelper.registerBlockModel(MosaicStateModel.Unbaked.ID, MosaicStateModel.Unbaked.CODEC);

        NeoForgeClientRegistryHelper.MENU_SCREENS.register(bus);
        NeoForgeClientRegistryHelper.ITEM_MODEL_TYPES.register(bus);
        NeoForgeClientRegistryHelper.BLOCK_STATE_MODEL_TYPES.register(bus);
        NeoForgeClientRegistryHelper.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPES.register(bus);
    }
}