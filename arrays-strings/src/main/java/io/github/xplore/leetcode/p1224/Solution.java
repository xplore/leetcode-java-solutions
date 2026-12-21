package io.github.xplore.leetcode.p1224;

import java.util.*;
import java.math.*;

// Approach: track count per number and frequency of counts. The prefix is valid if all counts are 1, one number has count 1 and the rest share one count, or one number has one extra occurrence.
// Time: O(n), Space: O(n).
public class Solution {
    public int maxEqualFreq(int[] nums) {
        int numsLength = nums.length;
        // cnt[v] = occurrences of v; freq[c] = how many values occur c times.
        int[] cnt = new int[100001];
        int[] freq = new int[numsLength + 2];
        int maxF = 0, res = 0;
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            int toNode = nums[numsIndex];
            // Move the value from its old frequency bucket to the new one.
            if (cnt[toNode] > 0) freq[cnt[toNode]]--;
            cnt[toNode]++;
            freq[cnt[toNode]]++;
            if (cnt[toNode] > maxF) maxF = cnt[toNode];
            // Check the three valid shapes: all ones; one single value left after removal; one value with one extra.
            if (maxF == 1
                    || maxF * freq[maxF] == numsIndex
                    || (maxF - 1) * (freq[maxF - 1] + 1) == numsIndex && freq[maxF] == 1) {
                res = numsIndex + 1;
            }
        }
        return res;
    }
}
