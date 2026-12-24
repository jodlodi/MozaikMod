package com.mod.mozaik.client.actions;

import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

@NullMarked
public class MultiMouseActions implements ItemSlotMouseAction {
	private final @Nullable ItemSlotMouseAction a;
	private final @Nullable ItemSlotMouseAction b;

	public MultiMouseActions(@Nullable ItemSlotMouseAction a, @Nullable ItemSlotMouseAction b) {
		this.a = a;
		this.b = b;
	}

	@SuppressWarnings("All")
	private Optional<ItemSlotMouseAction> getAction(Slot slot) {
		if (this.a != null && this.a.matches(slot)) return Optional.ofNullable(this.a);
		else if (this.b != null && this.b.matches(slot)) return Optional.ofNullable(this.b);
		return Optional.empty();
	}

	@Override
	public boolean matches(Slot slot) {
		return this.getAction(slot).map(action -> action.matches(slot)).orElse(false);
	}

	@Override
	public boolean onMouseScrolled(double scrollX, double scrollY, int slotIndex, ItemStack itemStack) {
		return this.getAction(new FakeSlot(itemStack)).map(action -> action.onMouseScrolled(scrollX, scrollY, slotIndex, itemStack)).orElse(false);
	}

	@Override
	public void onStopHovering(Slot hoveredSlot) {
		this.getAction(hoveredSlot).ifPresent(action -> action.onStopHovering(hoveredSlot));
	}

	@Override
	public void onSlotClicked(Slot slot, ContainerInput containerInput) {
		this.getAction(slot).ifPresent(action -> action.onSlotClicked(slot, containerInput));
	}

	private static class FakeSlot extends Slot {
		public FakeSlot(ItemStack stack) {
			super(new SimpleContainer(stack), 0, 0, 0, Section.CONTAINER);
		}
	}
}
