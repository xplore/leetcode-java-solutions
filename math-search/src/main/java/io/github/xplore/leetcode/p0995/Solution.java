package io.github.xplore.leetcode.p0995;

import java.util.*;
import java.math.*;

// Approach: greedy left to right with flips tracked in-place: a flip started at i is marked (value 2) and expires after k positions.
// Flip whenever the current bit (after pending flips) is 0.
// Time: O(n), Space: O(1).
public class Solution {
    public int minKBitFlips(int[] nums, int flipLength) {
        int numsLength = nums.length;
        int flipped = 0, res = 0;
        for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) {
            // A flip that started k positions ago stops affecting us.
            if (numsIndex >= flipLength && nums[numsIndex - flipLength] == 2) {
                flipped ^= 1;
            }
            // The effective bit is 0: start a flip here.
            if (nums[numsIndex] == flipped) {
                // Not enough room for a full flip window.
                if (numsIndex + flipLength > numsLength) {
                    return -1;
                }
                nums[numsIndex] = 2;
                flipped ^= 1;
                res++;
            }
        }
        return res;
    }
}
