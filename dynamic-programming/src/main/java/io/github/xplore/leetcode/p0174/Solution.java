package io.github.xplore.leetcode.p0174;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int columns = dungeon[0].length;
        int[] health = new int[columns + 1];
        Arrays.fill(health, Integer.MAX_VALUE);
        health[columns - 1] = 1;
        for (int row = dungeon.length - 1; row >= 0; row--) {
            for (int column = columns - 1; column >= 0; column--) {
                health[column] = Math.max(1,
                        Math.min(health[column], health[column + 1]) - dungeon[row][column]);
            }
        }
        return health[0];
    }
}
