package io.github.xplore.leetcode.p0798;

import java.util.*;
import java.math.*;

// Approach: for each element, compute the range of rotations for which it scores a point and record it with a difference array;
// then prefix-sum to get the score of every rotation.
// Time: O(n), Space: O(n).
public class Solution {
    public int bestRotation(int[] nums) {
        int numsLength = nums.length;
        int[] diff = new int[numsLength];
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            // The element scores for rotations in [low, high) (cyclic).
            int low = (numsIndex + 1) % numsLength;
            int high = (numsIndex - nums[numsIndex] + numsLength + 1) % numsLength;
            diff[low]++;
            diff[high]--;
            // Range wraps around the end.
            if (low >= high) {
                diff[0]++;
            }
        }
        int best = 0, bestScore = Integer.MIN_VALUE, score = 0;
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            score += diff[numsIndex];
            if (score > bestScore) {
                bestScore = score;
                best = numsIndex;
            }
        }
        return best;
    }
}
