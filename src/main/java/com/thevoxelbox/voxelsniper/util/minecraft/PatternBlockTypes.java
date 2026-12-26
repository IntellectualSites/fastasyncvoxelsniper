package com.thevoxelbox.voxelsniper.util.minecraft;

import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockType;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Finds the block types a WorldEdit pattern is made of.
 */
public final class PatternBlockTypes {

    private PatternBlockTypes() {
    }

    /**
     * Collect the block types a pattern is made of, including those of nested patterns.
     * <p>
     * Most WorldEdit patterns do not expose the patterns or blocks they wrap, so their fields are inspected. Blocks which are
     * only known when the pattern is applied (clipboard contents, expressions, type swaps...) are not reported.
     *
     * @param pattern the pattern
     * @return the block types
     * @since TODO
     */
    public static Set<BlockType> collect(Pattern pattern) {
        Set<BlockType> blockTypes = new HashSet<>();
        collect(pattern, blockTypes, Collections.newSetFromMap(new IdentityHashMap<>()));
        return blockTypes;
    }

    private static void collect(Object value, Set<BlockType> blockTypes, Set<Object> visited) {
        if (value instanceof BlockType blockType) {
            blockTypes.add(blockType);
        } else if (value instanceof BlockStateHolder<?> block) {
            blockTypes.add(block.getBlockType());
        } else if (value instanceof Pattern) {
            if (visited.add(value)) {
                collectFields(value, blockTypes, visited);
            }
        } else if (value instanceof Object[] array) {
            for (Object element : array) {
                collect(element, blockTypes, visited);
            }
        } else if (value instanceof Map<?, ?> map) {
            map.keySet().forEach(key -> collect(key, blockTypes, visited));
            map.values().forEach(element -> collect(element, blockTypes, visited));
        } else if (value instanceof Collection<?> collection) {
            collection.forEach(element -> collect(element, blockTypes, visited));
        }
    }

    private static void collectFields(Object pattern, Set<BlockType> blockTypes, Set<Object> visited) {
        for (Class<?> type = pattern.getClass(); type != Object.class; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || field.getType().isPrimitive()) {
                    continue;
                }
                try {
                    field.setAccessible(true);
                    collect(field.get(pattern), blockTypes, visited);
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Cannot inspect pattern " + type.getName(), e);
                }
            }
        }
    }

}
