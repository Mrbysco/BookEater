package com.mrbysco.bookeater.datagen.client;

import com.mrbysco.bookeater.BookEater;
import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;

public class BookModelProvider extends ModelProvider {
	public BookModelProvider(PackOutput output) {
		super(output, BookEater.MOD_ID);
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		createCrossBlockWithDefaultItem(blockModels, ModRegistry.THORNS_BLOCK.get(), BlockModelGenerators.PlantType.NOT_TINTED);
	}

	/**
	 * Custom cross creation that adds the cutout render type to the block model
	 *
	 * @param blockModels the block model generator
	 * @param block       the block to create the model for
	 * @param plantType   the plant type to use for texture mapping
	 */
	public void createCrossBlockWithDefaultItem(BlockModelGenerators blockModels, Block block, BlockModelGenerators.PlantType plantType) {
		blockModels.registerSimpleItemModel(block.asItem(), plantType.createItemModel(blockModels, block));
		this.createCrossBlock(blockModels, block, plantType);
	}

	public void createCrossBlock(BlockModelGenerators blockModels, Block block, BlockModelGenerators.PlantType plantType) {
		TextureMapping texturemapping = plantType.getTextureMapping(block);
		this.createCrossBlock(blockModels, block, plantType, texturemapping);
	}

	public void createCrossBlock(BlockModelGenerators blockModels, Block block, BlockModelGenerators.PlantType plantType, TextureMapping textureMapping) {
		MultiVariant multivariant = BlockModelGenerators.plainVariant(
				plantType.getCross().extend().renderType("cutout").build()
						.create(block, textureMapping, blockModels.modelOutput));
		blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, multivariant));

	}
}
