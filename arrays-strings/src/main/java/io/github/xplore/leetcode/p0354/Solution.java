package io.github.xplore.leetcode.p0354;

import java.util.*;
import java.math.*;

// Approach: sort by width ascending (height descending for ties so equal widths cannot nest), then find the longest increasing subsequence of heights.
// Time: O(n log n), Space: O(n).
import java.util.Arrays;
public class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        // Equal widths sorted by descending height, so they cannot chain.
        Arrays.sort(envelopes, (first, second) -> first[0] == second[0]
                ? Integer.compare(second[1], first[1]) : Integer.compare(first[0], second[0]));
        // LIS with binary search over 'tails'.
        int[] tails = new int[envelopes.length];
        int length = 0;
        for (int[] envelope : envelopes) {
            int low = 0, high = length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (tails[middle] < envelope[1]) low = middle + 1;
                else high = middle;
            }
            tails[low] = envelope[1];
            if (low == length) length++;
        }
        return length;
    }
}
