package io.github.xplore.leetcode.p1458;

import java.util.*;
import java.math.*;

// Approach: DP over prefixes. For the first i numbers of nums1 and first j numbers of nums2, keep the best non-empty dot product.
// Either skip a number from one array, or pair the two current numbers and extend an earlier result only when it is positive.
// Time: O(firstLength * secondLength), Space: O(secondLength)
import java.util.*;

public class Solution {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int firstLength = nums1.length;
        int secondLength = nums2.length;
        // marker for "no non-empty subsequence yet"
        int noValue = Integer.MIN_VALUE;
        int[] previousRow = new int[secondLength + 1];
        int[] currentRow = new int[secondLength + 1];
        Arrays.fill(previousRow, noValue);
        // process each prefix of nums1
        for (int firstIndex = 1; firstIndex <= firstLength; firstIndex++) {
            currentRow[0] = noValue;
            for (int secondIndex = 1; secondIndex <= secondLength; secondIndex++) {
                int pairProduct = nums1[firstIndex - 1] * nums2[secondIndex - 1];
                // pair the two current numbers, adding the earlier best only if it helps
                int usingPair = pairProduct + Math.max(0, previousRow[secondIndex - 1]);
                // or skip the current number of either array
                int skipping = Math.max(previousRow[secondIndex], currentRow[secondIndex - 1]);
                currentRow[secondIndex] = Math.max(usingPair, skipping);
            }
            int[] swapRow = previousRow;
            previousRow = currentRow;
            currentRow = swapRow;
        }
        // best over full prefixes of both arrays
        return previousRow[secondLength];
    }
}
