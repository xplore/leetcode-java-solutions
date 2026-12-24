package io.github.xplore.leetcode.p1505;

import java.util.*;
import java.math.*;

// Approach: Build the answer digit by digit. For each position try the smallest digit whose first remaining occurrence
// can be moved to the front using at most k swaps; the cost is its original index minus the count of already removed digits before it.
// A Fenwick tree counts removed digits before an index.
// Time: O(10 * n log n), Space: O(n)
import java.util.*;

public class Solution {
    public String minInteger(String num, int k) {
        int digitCount = num.length();
        int remainingSwaps = k;

        // Count the occurrences of each digit and store their positions in increasing order
        int[] occurrenceCounts = new int[10];
        for (int position = 0; position < digitCount; position++) {
            occurrenceCounts[num.charAt(position) - '0']++;
        }
        int[][] digitPositions = new int[10][];
        for (int digit = 0; digit < 10; digit++) {
            digitPositions[digit] = new int[occurrenceCounts[digit]];
        }
        int[] fillCounts = new int[10];
        for (int position = 0; position < digitCount; position++) {
            int digit = num.charAt(position) - '0';
            digitPositions[digit][fillCounts[digit]++] = position;
        }

        // Pointer to the first unused occurrence of each digit
        int[] nextOccurrence = new int[10];
        // Fenwick tree storing which original positions were already moved out
        int[] removedTree = new int[digitCount + 1];
        StringBuilder result = new StringBuilder(digitCount);

        for (int outputIndex = 0; outputIndex < digitCount; outputIndex++) {
            // Try digits from smallest to largest and take the first affordable one
            for (int digit = 0; digit < 10; digit++) {
                if (nextOccurrence[digit] == digitPositions[digit].length) {
                    continue;
                }
                int originalPosition = digitPositions[digit][nextOccurrence[digit]];

                // Number of digits still in front of this one equals its position minus removed digits before it
                int removedBefore = 0;
                for (int treeIndex = originalPosition; treeIndex > 0; treeIndex -= treeIndex & -treeIndex) {
                    removedBefore += removedTree[treeIndex];
                }
                int swapCost = originalPosition - removedBefore;

                if (swapCost <= remainingSwaps) {
                    // Spend the swaps, record the digit and mark its original position as removed
                    remainingSwaps -= swapCost;
                    result.append((char) ('0' + digit));
                    nextOccurrence[digit]++;
                    for (int treeIndex = originalPosition + 1; treeIndex <= digitCount; treeIndex += treeIndex & -treeIndex) {
                        removedTree[treeIndex]++;
                    }
                    break;
                }
            }
        }
        return result.toString();
    }
}
