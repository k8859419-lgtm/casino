package com.casino.mod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Строит большое здание казино 21x21, высота 10 блоков.
 * origin - точка на уровне земли (y = первый блок воздуха над поверхностью).
 * Вход находится на западной стене.
 */
public class CasinoBuilder {
    private static final int SIZE = 21;
    private static final int HEIGHT = 10;

    public static void build(ServerLevel level, BlockPos origin) {
        int x0 = origin.getX();
        int y0 = origin.getY();
        int z0 = origin.getZ();

        BlockState air = Blocks.AIR.defaultBlockState();
        BlockState floor = Blocks.SMOOTH_STONE.defaultBlockState();
        BlockState carpet = Blocks.RED_CARPET.defaultBlockState();
        BlockState stone = Blocks.STONE_BRICKS.defaultBlockState();
        BlockState gold = Blocks.GOLD_BLOCK.defaultBlockState();
        BlockState glass = Blocks.GLASS.defaultBlockState();
        BlockState neon = Blocks.RED_CONCRETE.defaultBlockState();
        BlockState roof = Blocks.DEEPSLATE_TILES.defaultBlockState();
        BlockState lamp = Blocks.GLOWSTONE.defaultBlockState();
        BlockState machine = ModRegistry.SLOT_MACHINE.get().defaultBlockState();

        // 1. Очистка territory (включая деревья и траву над поверхностью)
        for (int dx = 0; dx < SIZE; dx++)
            for (int dz = 0; dz < SIZE; dz++)
                for (int dy = 0; dy <= HEIGHT + 3; dy++)
                    set(level, x0 + dx, y0 + dy, z0 + dz, air);

        // 2. Пол и красный ковёр внутри
        for (int dx = 0; dx < SIZE; dx++)
            for (int dz = 0; dz < SIZE; dz++)
                set(level, x0 + dx, y0, z0 + dz, floor);

        for (int dx = 1; dx < SIZE - 1; dx++)
            for (int dz = 1; dz < SIZE - 1; dz++)
                set(level, x0 + dx, y0 + 1, z0 + dz, carpet);

        // 3. Стены
        for (int dy = 1; dy < HEIGHT; dy++) {
            for (int dx = 0; dx < SIZE; dx++) {
                for (int dz = 0; dz < SIZE; dz++) {
                    boolean edge = dx == 0 || dx == SIZE - 1 || dz == 0 || dz == SIZE - 1;
                    if (!edge) continue;

                    boolean corner = (dx == 0 || dx == SIZE - 1) && (dz == 0 || dz == SIZE - 1);
                    BlockState s;
                    if (corner) {
                        s = gold;
                    } else if (dy == HEIGHT - 1) {
                        s = neon;
                    } else if ((dy == 4 || dy == 5) && (dx + dz) % 4 == 0) {
                        s = glass;
                    } else {
                        s = stone;
                    }
                    set(level, x0 + dx, y0 + dy, z0 + dz, s);
                }
            }
        }

        // 4. Вход на западной стене (dx = 0), ширина 3, высота 3
        for (int dz = 9; dz <= 11; dz++)
            for (int dy = 1; dy <= 3; dy++)
                set(level, x0, y0 + dy, z0 + dz, air);

        // 5. Крыша с золотой окантовкой
        for (int dx = 0; dx < SIZE; dx++) {
            for (int dz = 0; dz < SIZE; dz++) {
                boolean edge = dx == 0 || dx == SIZE - 1 || dz == 0 || dz == SIZE - 1;
                set(level, x0 + dx, y0 + HEIGHT, z0 + dz, edge ? gold : roof);
            }
        }

        // 6. Игровые автоматы вдоль восточной стены
        for (int dz : new int[]{4, 7, 10, 13, 16}) {
            set(level, x0 + 18, y0 + 1, z0 + dz, machine);
        }

        // 7. Освещение под потолком
        for (int dx : new int[]{5, 10, 15}) {
            for (int dz : new int[]{5, 10, 15}) {
                set(level, x0 + dx, y0 + HEIGHT - 1, z0 + dz, lamp);
            }
        }
    }

    private static void set(ServerLevel level, int x, int y, int z, BlockState state) {
        level.setBlock(new BlockPos(x, y, z), state, 2);
    }
}
