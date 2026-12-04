package io.github.xplore.leetcode.p0300;

import java.util.*;
import java.math.*;

public class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length];
        int length = 0;
        for (int value : nums) {
            int low = 0, high = length;
            while (low < high) {
                int middle = low + (high - low) / 2;
                if (tails[middle] < value) low = middle + 1;
                else high = middle;
            }
            tails[low] = value;
            if (low == length) length++;
        }
        return length;
    }
}
