package io.github.xplore.leetcode.p0239;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        int[] queue = new int[k];
        int head = 0, size = 0;
        for (int i = 0; i < nums.length; i++) {
            if (size > 0 && queue[head] <= i - k) {
                head = (head + 1) % k;
                size--;
            }
            while (size > 0 && nums[queue[(head + size - 1) % k]] <= nums[i]) size--;
            queue[(head + size) % k] = i;
            size++;
            if (i >= k - 1) result[i - k + 1] = nums[queue[head]];
        }
        return result;
    }
}
