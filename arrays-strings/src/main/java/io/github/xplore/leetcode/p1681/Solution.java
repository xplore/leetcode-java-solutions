package io.github.xplore.leetcode.p1681;

import java.util.*;
import java.math.*;

// Approach: Sort values, precompute the cost of every valid group mask (size groupSize, all distinct),
// then bitmask DP: always fill the group containing the lowest unused element.
// Time: O(3^n) worst case (n <= 16, far fewer in practice), Space: O(2^n)
import java.util.Arrays;

public class Solution {
    public int minimumIncompatibility(int[] nums, int k) {
        int elementCount = nums.length;
        int groupSize = elementCount / k;
        if (groupSize == 1) {
            return 0;
        }
        // Sort so that min and max of a mask are its lowest and highest set bits
        int[] sortedValues = nums.clone();
        Arrays.sort(sortedValues);
        int fullMask = (1 << elementCount) - 1;
        final int impossible = Integer.MAX_VALUE;

        // groupCost[mask] = max - min for valid groups, impossible otherwise
        int[] groupCost = new int[1 << elementCount];
        Arrays.fill(groupCost, impossible);
        for (int mask = 1; mask <= fullMask; mask++) {
            if (Integer.bitCount(mask) != groupSize) {
                continue;
            }
            boolean hasDuplicate = false;
            int previousValue = -1;
            for (int position = 0; position < elementCount; position++) {
                if ((mask >> position & 1) == 0) {
                    continue;
                }
                if (sortedValues[position] == previousValue) {
                    hasDuplicate = true;
                    break;
                }
                previousValue = sortedValues[position];
            }
            if (!hasDuplicate) {
                int lowestPosition = Integer.numberOfTrailingZeros(mask);
                int highestPosition = 31 - Integer.numberOfLeadingZeros(mask);
                groupCost[mask] = sortedValues[highestPosition] - sortedValues[lowestPosition];
            }
        }

        // bestCost[used] = minimal total cost to partition the used elements into full groups
        int[] bestCost = new int[1 << elementCount];
        Arrays.fill(bestCost, impossible);
        bestCost[0] = 0;
        for (int used = 0; used < fullMask; used++) {
            if (bestCost[used] == impossible) {
                continue;
            }
            // The next group must contain the lowest unused element
            int free = fullMask & ~used;
            int lowestFreeBit = free & -free;
            int others = free ^ lowestFreeBit;
            // Enumerate all submasks of the other free elements
            int subset = others;
            while (true) {
                if (Integer.bitCount(subset) == groupSize - 1) {
                    int group = subset | lowestFreeBit;
                    int cost = groupCost[group];
                    if (cost != impossible) {
                        int next = used | group;
                        int candidate = bestCost[used] + cost;
                        if (candidate < bestCost[next]) {
                            bestCost[next] = candidate;
                        }
                    }
                }
                if (subset == 0) {
                    break;
                }
                subset = (subset - 1) & others;
            }
        }
        // Final result
        return bestCost[fullMask] == impossible ? -1 : bestCost[fullMask];
    }
}
