package io.github.xplore.leetcode.p0321;

import java.util.*;
import java.math.*;

// Approach: take i digits from nums1 and k-i from nums2 as the largest subsequences (monotonic stack), merge them lexicographically, keep the best.
// Time: O(k * (m + n + k)), Space: O(k).
public class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int resultLength) {
        int[] best = new int[resultLength];
        // Try every split of the k digits between the two arrays.
        for (int take = Math.max(0, resultLength - nums2.length); take <= Math.min(resultLength, nums1.length); take++) {
            int[] first = select(nums1, take), second = select(nums2, resultLength - take);
            int[] candidate = new int[resultLength];
            int index = 0, innerIndex = 0;
            // Merge the two chosen subsequences into the largest possible number.
            for (int position = 0; position < resultLength; position++) {
                candidate[position] = greater(first, index, second, innerIndex) ? first[index++] : second[innerIndex++];
            }
            if (greater(candidate, 0, best, 0)) best = candidate;
        }
        return best;
    }
    // Largest subsequence of the given length using a monotonic stack with 'discard' removals left.
    private int[] select(int[] nums, int length) {
        int[] result = new int[length];
        int size = 0, discard = nums.length - length;
        for (int value : nums) {
            while (size > 0 && discard > 0 && result[size - 1] < value) {
                size--;
                discard--;
            }
            if (size < length) result[size++] = value;
            else discard--;
        }
        return result;
    }
    // Lexicographic comparison of suffixes (a shorter exhausted suffix loses).
    private boolean greater(int[] firstValues, int index, int[] secondValues, int innerIndex) {
        while (index < firstValues.length && innerIndex < secondValues.length && firstValues[index] == secondValues[innerIndex]) {
            index++;
            innerIndex++;
        }
        return innerIndex == secondValues.length || (index < firstValues.length && firstValues[index] > secondValues[innerIndex]);
    }
}
