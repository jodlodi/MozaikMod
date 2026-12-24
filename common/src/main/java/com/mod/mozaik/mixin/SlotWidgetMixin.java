package com.mod.mozaik.mixin;

import com.mod.mozaik.client.actions.MultiMouseActions;
import com.mod.mozaik.client.actions.ShardBagMouseActions;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public class SlotWidgetMixin {

	@Inject(method = "<init>", at = @At(value = "TAIL"))
	private void onInit(Slot slot, Minecraft minecraft, int containerWidth, int leftPos, int topPos, SlotWidget.TooltipProvider tooltipProvider, CallbackInfo ci) {
		SlotWidget widget = (SlotWidget) (Object) this;
		widget.itemSlotMouseAction = new MultiMouseActions(new ShardBagMouseActions(minecraft), widget.itemSlotMouseAction);
	}
}
