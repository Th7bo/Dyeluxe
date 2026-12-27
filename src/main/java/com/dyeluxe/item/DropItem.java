package com.dyeluxe.item;

import com.dyeluxe.render.HeadItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.DyedItemColor;

import java.util.function.Supplier;

public record DropItem(Supplier<Item> item, String skin, Identifier packModel, boolean glint, Integer leatherColour) {
	public static DropItem head(String skin) {
		return new DropItem(() -> Items.PLAYER_HEAD, skin, null, false, null);
	}

	public static DropItem plain(Supplier<Item> item) {
		return new DropItem(item, null, null, false, null);
	}

	public static DropItem leather(Supplier<Item> armour, int colour) {
		return new DropItem(armour, null, null, false, colour);
	}

	public static DropItem book() {
		return plain(() -> Items.ENCHANTED_BOOK);
	}

	public static DropItem fromHypixelsPack(String model) {
		Identifier packModel = Identifier.fromNamespaceAndPath("hypixel_skyblock", "item/" + model);
		return new DropItem(() -> Items.PAPER, null, packModel, false, null);
	}

	public DropItem withoutPack(Supplier<Item> plainItem) {
		return new DropItem(plainItem, skin, packModel, glint, leatherColour);
	}

	public DropItem shiny() {
		return new DropItem(item, skin, packModel, true, leatherColour);
	}

	public boolean needsPack() {
		return packModel != null;
	}

	private boolean packLoaded() {
		Identifier modelFile = packModel.withPath(path -> "items/" + path + ".json");
		return Minecraft.getInstance().getResourceManager().getResource(modelFile).isPresent();
	}

	public ItemStack stack(String name) {
		if (needsPack() && !packLoaded()) return new ItemStack(item.get());
		ItemStack stack = skin == null ? new ItemStack(item.get()) : HeadItem.of(name, skin);
		if (glint) stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
		if (packModel != null) stack.set(DataComponents.ITEM_MODEL, packModel);
		if (leatherColour != null) stack.set(DataComponents.DYED_COLOR, new DyedItemColor(leatherColour));
		return stack;
	}

	public ItemStack stackWithId(String name, String skyBlockId) {
		ItemStack stack = stack(name);
		boolean packMissing = needsPack() && !stack.has(DataComponents.ITEM_MODEL);
		if (packMissing) return stack;
		CompoundTag id = new CompoundTag();
		id.putString("id", skyBlockId);
		stack.set(DataComponents.CUSTOM_DATA, CustomData.of(id));
		return stack;
	}

	public void warmHead(String name, SkinManager skins) {
		if (skin != null) skins.get(HeadItem.profile(name, skin));
	}
}
