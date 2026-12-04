package io.github.xplore.leetcode.p0220;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        Map<Long, Long> buckets = new HashMap<>();
        long width = (long) valueDiff + 1;
        for (int i = 0; i < nums.length; i++) {
            long value = nums[i];
            long bucket = Math.floorDiv(value, width);
            if (buckets.containsKey(bucket)) return true;
            Long lower = buckets.get(bucket - 1);
            Long upper = buckets.get(bucket + 1);
            if (lower != null && value - lower <= valueDiff) return true;
            if (upper != null && upper - value <= valueDiff) return true;
            buckets.put(bucket, value);
            if (i >= indexDiff) buckets.remove(Math.floorDiv((long) nums[i - indexDiff], width));
        }
        return false;
    }
}
