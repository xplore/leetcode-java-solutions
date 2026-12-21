package io.github.xplore.leetcode.p0174;

import java.util.*;
import java.math.*;

// Approach: DP from the bottom-right: health[column] = minimum health needed when entering that cell.
// Time: O(m*n), Space: O(n).
import java.util.Arrays;
public class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int columns = dungeon[0].length;
        int[] health = new int[columns + 1];
        Arrays.fill(health, Integer.MAX_VALUE);
        // The princess cell needs at least 1 health after fighting.
        health[columns - 1] = 1;
        for (int row = dungeon.length - 1; row >= 0; row--) {
            for (int column = columns - 1; column >= 0; column--) {
                // Need the cheaper of down/right path, minus this cell's effect, never below 1.
                health[column] = Math.max(1,
                        Math.min(health[column], health[column + 1]) - dungeon[row][column]);
            }
        }
        return health[0];
    }
}
