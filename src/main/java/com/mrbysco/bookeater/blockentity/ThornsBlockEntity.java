package com.mrbysco.bookeater.blockentity;

import com.mrbysco.bookeater.registry.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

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
	public void preRemoveSideEffects(BlockPos pos, BlockState state) {
		super.preRemoveSideEffects(pos, state);
		restoreBlock();
	}

	@Override
	protected void saveAdditional(ValueOutput output) {
		super.saveAdditional(output);
		output.putInt("timer", timer);
		if (storedState != null) {
			output.store("storedBlockState", BlockState.CODEC, storedState);
		}
		if (storedBlockTag != null) {
			output.store("storedBlockTag", CompoundTag.CODEC, storedBlockTag);
		}
	}

	@Override
	protected void loadAdditional(ValueInput input) {
		super.loadAdditional(input);
		this.timer = input.getIntOr("timer", 0);
		Optional<BlockState> storedBlockState = input.read("storedBlockState", BlockState.CODEC);
		if (storedBlockState.isPresent()) {
			storedState = storedBlockState.get();
			if (storedState.isAir()) {
				storedState = null;
			}
		}
		storedBlockTag = input.read("storedBlockTag", CompoundTag.CODEC).orElse(new CompoundTag());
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
