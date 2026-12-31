package com.vomiter.soulfiredspells.common.block;

import com.vomiter.soulfiredspells.config.SFSServerConfig;
import com.vomiter.soulfiredspells.registry.SFSBlockTags;
import it.crystalnest.soul_fire_d.api.FireManager;
import it.crystalnest.soul_fire_d.api.type.FireTypeChanger;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoulFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class SorcerySoulFire extends SoulFireBlock {
    public SorcerySoulFire(Properties properties) {
        super(properties);
        ((FireTypeChanger) this).setFireType(FireManager.SOUL_FIRE_TYPE);
    }

    @Override
    protected boolean canSurvive(@NotNull BlockState state, @NotNull LevelReader level, @NotNull BlockPos pos) {
        return true;
    }

    @Override
    protected void randomTick(@NotNull BlockState state, @NotNull ServerLevel level, @NotNull BlockPos pos, @NotNull RandomSource random) {
        BlockState soulFire = Blocks.SOUL_FIRE.defaultBlockState();
        if (soulFire.canSurvive(level, pos)) {
            level.setBlockAndUpdate(pos, soulFire);
            return;
        }

        int roll = random.nextInt(4);
        if (roll == 0) {
            BlockState fire = BaseFireBlock.getState(level, pos);
            if (fire.canSurvive(level, pos)) {
                level.setBlockAndUpdate(pos, fire);
            } else {
                level.removeBlock(pos, false);
            }
            return;
        }

        if (!SFSServerConfig.CONVERT_SOUL_BLOCK.get()) {
            return;
        }

        if (roll == 1) {
            BlockPos below = pos.below();
            BlockState support = level.getBlockState(below);
            if (support.is(SFSBlockTags.CONVERT_TO_SOUL_SAND)) {
                level.setBlockAndUpdate(below, Blocks.SOUL_SAND.defaultBlockState());
            } else if (support.is(SFSBlockTags.CONVERT_TO_SOUL_SOIL)) {
                level.setBlockAndUpdate(below, Blocks.SOUL_SOIL.defaultBlockState());
            }
            if (random.nextInt(4) == 0) {
                level.removeBlock(pos, false);
            }
        }
    }
}
