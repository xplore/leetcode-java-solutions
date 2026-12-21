package io.github.xplore.leetcode.p1036;

import java.util.*;
import java.math.*;

// Approach: with at most n blocked cells, they can enclose at most n(n-1)/2 cells. Run BFS from the source and target; if either escapes beyond that many cells (or reaches the other), it is not blocked in.
// Time: O(n^2), Space: O(n^2).
import java.util.*;

public class Solution {
    private static final int LIM = 1_000_000;

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        int rowCount = blocked.length;
        if (rowCount < 2) return true;
        Set<Long> block = new HashSet<>();
        for (int[] values : blocked) {
            block.add((long) values[0] * LIM + values[1]);
        }
        // Maximum area a wall of n blocks can enclose.
        int limit = rowCount * (rowCount - 1) / 2;
        // Both source and target must escape (or meet).
        return bfs(block, source, target, limit) && bfs(block, target, source, limit);
    }

    private boolean bfs(Set<Long> block, int[] values, int[] otherValues, int limit) {
        int[] xOffsets = {1, -1, 0, 0};
        int[] yOffsets = {0, 0, 1, -1};
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(values);
        seen.add((long) values[0] * LIM + values[1]);
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int direction = 0; direction < 4; direction++) {
                int column = cur[0] + xOffsets[direction], row = cur[1] + yOffsets[direction];
                if (column < 0 || row < 0 || column >= LIM || row >= LIM) continue;
                long key = (long) column * LIM + row;
                if (block.contains(key) || !seen.add(key)) continue;
                if (column == otherValues[0] && row == otherValues[1]) return true;
                queue.add(new int[] {column, row});
            }
            // Visited more cells than any enclosure could hold: free.
            if (seen.size() > limit) return true;
        }
        return false;
    }
}
