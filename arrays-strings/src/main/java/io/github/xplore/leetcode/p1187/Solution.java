package io.github.xplore.leetcode.p1187;

import java.util.*;
import java.math.*;

// Approach: DP where memo[k] = smallest possible last value of a strictly increasing prefix using exactly k replacements. arr2 is sorted and de-duplicated.
// Time: O(n * m * log m), Space: O(n).
import java.util.*;

public class Solution {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        // Sort and remove duplicates from arr2.
        Arrays.sort(arr2);
        int middle = 0;
        for (int arr2Index = 0; arr2Index < arr2.length; arr2Index++) {
            if (arr2Index == 0 || arr2[arr2Index] != arr2[arr2Index - 1]) arr2[middle++] = arr2[arr2Index];
        }
        int arr1Length = arr1.length;
        final int INF = Integer.MAX_VALUE;
        int[] memo = new int[arr1Length + 1];
        Arrays.fill(memo, INF);
        // memo[0] = -1: nothing used yet.
        memo[0] = -1;
        int maxOps = 0;
        for (int arr1Index = 0; arr1Index < arr1Length; arr1Index++) {
            int xCoordinate = arr1[arr1Index];
            int top = Math.min(arr1Index + 1, middle);
            for (int thirdIndex = Math.min(top, maxOps + 1); thirdIndex >= 0; thirdIndex--) {
                int best = INF;
                // Keep arr1's own value if it is bigger than the last one.
                if (thirdIndex <= maxOps && memo[thirdIndex] != INF && xCoordinate > memo[thirdIndex]) best = xCoordinate;
                // Or replace it with the smallest arr2 value above the last one.
                if (thirdIndex > 0 && memo[thirdIndex - 1] != INF) {
                    int innerIndex = upper(arr2, middle, memo[thirdIndex - 1]);
                    if (innerIndex < middle && arr2[innerIndex] < best) best = arr2[innerIndex];
                }
                memo[thirdIndex] = best;
            }
            if (maxOps < top) maxOps = top;
        }
        // The smallest k with a valid prefix is the answer.
        for (int arr1Index = 0; arr1Index <= arr1Length; arr1Index++) if (memo[arr1Index] != INF) return arr1Index;
        return -1;
    }

    // First index in arr2 whose value is greater than the target.
    private int upper(int[] firstValues, int otherCount, int toNode) {
        int low = 0, high = otherCount;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (firstValues[mid] <= toNode) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
