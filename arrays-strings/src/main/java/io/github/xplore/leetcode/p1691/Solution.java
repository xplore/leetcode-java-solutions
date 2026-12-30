package io.github.xplore.leetcode.p1691;

import java.util.*;
import java.math.*;

// Approach: Sort the dimensions inside each cuboid, then sort all cuboids lexicographically.
// Then the best stack is a longest-weighted chain where each cuboid fits entirely on the previous one.
// Time: O(n^2 + n log n), Space: O(n)
import java.util.Arrays;

public class Solution {
    public int maxHeight(int[][] cuboids) {
        int cuboidCount = cuboids.length;
        // Orient every cuboid so that its largest side is the height (last entry)
        for (int[] cuboid : cuboids) {
            Arrays.sort(cuboid);
        }
        // Sort cuboids so any cuboid that can sit on another comes after it
        Arrays.sort(cuboids, (first, second) -> {
            if (first[0] != second[0]) return Integer.compare(first[0], second[0]);
            if (first[1] != second[1]) return Integer.compare(first[1], second[1]);
            return Integer.compare(first[2], second[2]);
        });
        // bestHeightEndingAt[x] = tallest stack whose top cuboid is x
        int[] bestHeightEndingAt = new int[cuboidCount];
        int answer = 0;
        for (int topIndex = 0; topIndex < cuboidCount; topIndex++) {
            int[] topCuboid = cuboids[topIndex];
            int bestBelow = 0;
            // Try every earlier cuboid as the one directly below
            for (int belowIndex = 0; belowIndex < topIndex; belowIndex++) {
                int[] belowCuboid = cuboids[belowIndex];
                if (belowCuboid[0] <= topCuboid[0]
                        && belowCuboid[1] <= topCuboid[1]
                        && belowCuboid[2] <= topCuboid[2]
                        && bestHeightEndingAt[belowIndex] > bestBelow) {
                    bestBelow = bestHeightEndingAt[belowIndex];
                }
            }
            bestHeightEndingAt[topIndex] = bestBelow + topCuboid[2];
            // Track the overall maximum
            if (bestHeightEndingAt[topIndex] > answer) {
                answer = bestHeightEndingAt[topIndex];
            }
        }
        return answer;
    }
}
