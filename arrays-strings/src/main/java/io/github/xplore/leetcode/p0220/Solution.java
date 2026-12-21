package io.github.xplore.leetcode.p0220;

import java.util.*;
import java.math.*;

// Approach: bucket the values with width valueDiff + 1, so two values in one bucket always differ by at most valueDiff;
// neighbouring buckets are checked explicitly. Only the last indexDiff elements are kept in the map.
// Time: O(n), Space: O(min(n, indexDiff)).
import java.util.*;
public class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        Map<Long, Long> buckets = new HashMap<>();
        long width = (long) valueDiff + 1;
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            long value = nums[numIndex];
            long bucket = Math.floorDiv(value, width);
            // Same bucket: difference is at most valueDiff.
            if (buckets.containsKey(bucket)) return true;
            // Check the neighbouring buckets.
            Long lower = buckets.get(bucket - 1);
            Long upper = buckets.get(bucket + 1);
            if (lower != null && value - lower <= valueDiff) return true;
            if (upper != null && upper - value <= valueDiff) return true;
            buckets.put(bucket, value);
            // Slide the window: drop the element that is now too far away.
            if (numIndex >= indexDiff) buckets.remove(Math.floorDiv((long) nums[numIndex - indexDiff], width));
        }
        return false;
    }
}
