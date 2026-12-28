package com.sockpupjay.terrafirmamon_logs.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;

public class ModdedLogPlacerItem extends Item {
    private final ResourceLocation targetBlockId;

    public ModdedLogPlacerItem(ResourceLocation targetBlockId, Properties properties) {
        super(properties);
        this.targetBlockId = targetBlockId;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        BlockPos pos = placeContext.getClickedPos();

        // Look up the specific block ID passed into this item
        Block targetBlock = BuiltInRegistries.BLOCK.get(this.targetBlockId);

        if (targetBlock == Blocks.AIR || !placeContext.canPlace()) {
            return InteractionResult.FAIL;
        }

        BlockState stateToPlace = targetBlock.getStateForPlacement(placeContext);
        if (stateToPlace == null) {
            stateToPlace = targetBlock.defaultBlockState();
        }

        if (!level.isClientSide) {
            level.setBlock(pos, stateToPlace, 3);
            if (context.getPlayer() != null && !context.getPlayer().getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }

        SoundType soundType = stateToPlace.getSoundType(level, pos, context.getPlayer());
        level.playSound(
                context.getPlayer(),
                pos,
                soundType.getPlaceSound(),
                SoundSource.BLOCKS,
                (soundType.getVolume() + 1.0F) / 2.0F,
                soundType.getPitch() * 0.8F
        );

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
