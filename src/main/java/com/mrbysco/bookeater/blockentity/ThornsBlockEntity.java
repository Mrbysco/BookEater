package com.mrbysco.bookeater.blockentity;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ThornsBlockEntity extends BlockEntity {
	private int timer;

	private BlockState storedState;
	private CompoundTag storedBlockTag;

	public ThornsBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState state) {
		super(blockEntityType, pos, state);
		this.timer = 100;
	}

	public ThornsBlockEntity(BlockPos pos, BlockState state) {
		this(ModRegistry.THORNS_BLOCK_ENTITY.get(), pos, state);
	}

	@Override
	protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
		super.saveAdditional(tag, provider);
		tag.putInt("timer", timer);
		if (storedState != null) {
			tag.put("storedBlockState", NbtUtils.writeBlockState(storedState));
		}
		if (storedBlockTag != null) {
			tag.put("storedBlockTag", storedBlockTag);
		}
	}

	@Override
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		restoreBlock();
	}

	@Override
	public void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
		super.loadAdditional(tag, provider);
		this.timer = tag.getIntOr("timer", 0);
		if (tag.contains("storedBlockState")) {
			storedState = NbtUtils.readBlockState(provider.lookupOrThrow(Registries.BLOCK), tag.getCompoundOrEmpty("storedBlockState"));
			if (storedState.isAir()) {
				storedState = null;
			}
		}
		if (tag.contains("storedBlockTag")) {
			storedBlockTag = tag.getCompoundOrEmpty("storedBlockTag");
		}
	}

	public static void serverTick(Level level, BlockPos pos, BlockState state, ThornsBlockEntity thornsBE) {
		if (thornsBE.timer-- <= 0) {
			thornsBE.restoreBlock();
		}
	}

	public void storeBlock(BlockState state, @Nullable CompoundTag tag) {
		this.storedState = state;
		this.storedBlockTag = tag;
	}

	public void restoreBlock() {
		if (storedState != null) {
			BlockPos pos = getBlockPos();
			if (level != null) {
				level.setBlockAndUpdate(pos, storedState);
				if (storedBlockTag != null) {
					BlockEntity storedEntity = BlockEntity.loadStatic(pos, storedState, storedBlockTag, level.registryAccess());
					if (storedEntity != null)
						level.setBlockEntity(storedEntity);
				}
			}
		}
	}
}
