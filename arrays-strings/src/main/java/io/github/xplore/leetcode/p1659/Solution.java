package io.github.xplore.leetcode.p1659;

import java.util.*;
import java.math.*;

// Approach: Broken-profile DP over cells in row-major order; the state is a base-3 mask of the last columnCount cells
// (0 empty, 1 introvert, 2 extrovert) plus remaining introverts and extroverts. The shorter side is used as the width.
// Time: O(m * n * 3^min(m,n) * I * E), Space: O(3^min(m,n) * I * E)
public class Solution {
    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        // Make the width the smaller dimension so the mask stays small.
        int rowCount = Math.max(m, n);
        int columnCount = Math.min(m, n);
        int introvertLimit = introvertsCount + 1;
        int extrovertLimit = extrovertsCount + 1;

        int[] powerOfThree = new int[columnCount + 1];
        powerOfThree[0] = 1;
        for (int index = 1; index <= columnCount; index++) {
            powerOfThree[index] = powerOfThree[index - 1] * 3;
        }
        int maskCount = powerOfThree[columnCount];

        // Base happiness of each person type and pairwise neighbor adjustment table.
        int[] baseHappiness = {0, 120, 40};
        int[][] neighborBonus = {
            {0, 0, 0},
            {0, -60, -10},
            {0, -10, 40}
        };

        int stateCount = maskCount * introvertLimit * extrovertLimit;
        int[] current = new int[stateCount];
        int[] next = new int[stateCount];
        java.util.Arrays.fill(current, -1);
        // Start: empty profile with all people still available.
        current[(0 * introvertLimit + introvertsCount) * extrovertLimit + extrovertsCount] = 0;

        // Process every cell in row-major order.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                java.util.Arrays.fill(next, -1);
                int columnPower = powerOfThree[columnIndex];
                for (int mask = 0; mask < maskCount; mask++) {
                    // Neighbor above is the digit at this column; neighbor left is the previous column digit.
                    int upType = (mask / columnPower) % 3;
                    int leftType = columnIndex > 0 ? (mask / powerOfThree[columnIndex - 1]) % 3 : 0;
                    int maskWithoutCell = mask - upType * columnPower;
                    for (int introvertsLeft = 0; introvertsLeft < introvertLimit; introvertsLeft++) {
                        for (int extrovertsLeft = 0; extrovertsLeft < extrovertLimit; extrovertsLeft++) {
                            int bestSoFar = current[(mask * introvertLimit + introvertsLeft) * extrovertLimit + extrovertsLeft];
                            if (bestSoFar < 0) {
                                continue;
                            }
                            // Try leaving the cell empty, placing an introvert, or placing an extrovert.
                            for (int placedType = 0; placedType < 3; placedType++) {
                                int newIntroverts = introvertsLeft;
                                int newExtroverts = extrovertsLeft;
                                if (placedType == 1) {
                                    if (introvertsLeft == 0) {
                                        continue;
                                    }
                                    newIntroverts--;
                                } else if (placedType == 2) {
                                    if (extrovertsLeft == 0) {
                                        continue;
                                    }
                                    newExtroverts--;
                                }
                                int gain = 0;
                                if (placedType != 0) {
                                    gain = baseHappiness[placedType]
                                        + neighborBonus[placedType][upType]
                                        + neighborBonus[placedType][leftType];
                                }
                                int newMask = maskWithoutCell + placedType * columnPower;
                                int target = (newMask * introvertLimit + newIntroverts) * extrovertLimit + newExtroverts;
                                int candidate = bestSoFar + gain;
                                if (candidate > next[target]) {
                                    next[target] = candidate;
                                }
                            }
                        }
                    }
                }
                int[] swap = current;
                current = next;
                next = swap;
            }
        }

        // Answer is the best value over all final states.
        int bestHappiness = 0;
        for (int stateIndex = 0; stateIndex < stateCount; stateIndex++) {
            if (current[stateIndex] > bestHappiness) {
                bestHappiness = current[stateIndex];
            }
        }
        return bestHappiness;
    }
}
