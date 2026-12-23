package io.github.xplore.leetcode.p1478;

import java.util.*;
import java.math.*;

// Approach: Sort the houses. One mailbox serving a block of consecutive houses is best at the median, and that block cost is O(1) with prefix sums.
// DP over mailbox count: bestCost[housesCovered] = cheapest way to cover the first housesCovered houses by choosing the last block start.
// Time: O(k * n^2), Space: O(n)
import java.util.*;

public class Solution {
    public int minDistance(int[] houses, int k) {
        Arrays.sort(houses);
        int houseCount = houses.length;
        int mailboxCount = k;
        int[] prefixSum = new int[houseCount + 1];
        for (int houseIndex = 0; houseIndex < houseCount; houseIndex++) {
            prefixSum[houseIndex + 1] = prefixSum[houseIndex] + houses[houseIndex];
        }
        int infinity = Integer.MAX_VALUE / 2;
        // previousBest[covered] = cheapest cost using the previous number of mailboxes
        int[] previousBest = new int[houseCount + 1];
        int[] currentBest = new int[houseCount + 1];
        Arrays.fill(previousBest, infinity);
        previousBest[0] = 0;
        for (int mailboxIndex = 1; mailboxIndex <= mailboxCount; mailboxIndex++) {
            currentBest[0] = infinity;
            for (int housesCovered = 1; housesCovered <= houseCount; housesCovered++) {
                int best = infinity;
                // the last mailbox serves houses splitPoint .. housesCovered - 1
                for (int splitPoint = mailboxIndex - 1; splitPoint < housesCovered; splitPoint++) {
                    if (previousBest[splitPoint] >= infinity) {
                        continue;
                    }
                    int candidate = previousBest[splitPoint] + blockCost(houses, prefixSum, splitPoint, housesCovered - 1);
                    best = Math.min(best, candidate);
                }
                currentBest[housesCovered] = best;
            }
            int[] swapBest = previousBest;
            previousBest = currentBest;
            currentBest = swapBest;
        }
        return previousBest[houseCount];
    }

    // total distance from houses firstHouse..lastHouse to a mailbox placed at their median
    private int blockCost(int[] houses, int[] prefixSum, int firstHouse, int lastHouse) {
        int medianIndex = (firstHouse + lastHouse) >>> 1;
        int medianPosition = houses[medianIndex];
        int leftDistance = medianPosition * (medianIndex - firstHouse) - (prefixSum[medianIndex] - prefixSum[firstHouse]);
        int rightDistance = (prefixSum[lastHouse + 1] - prefixSum[medianIndex + 1]) - medianPosition * (lastHouse - medianIndex);
        return leftDistance + rightDistance;
    }
}
