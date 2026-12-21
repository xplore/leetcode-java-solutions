package io.github.xplore.leetcode.p1235;

import java.util.*;
import java.math.*;

// Approach: sort jobs by end time. memo[i] = best profit using the first i jobs; for each job binary search the last job ending no later than its start.
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int startTimeLength = startTime.length;
        long[] keys = new long[startTimeLength];
        // Pack end time and index into a long so sorting by end time keeps the index.
        for (int startTimeIndex = 0; startTimeIndex < startTimeLength; startTimeIndex++) keys[startTimeIndex] = ((long) endTime[startTimeIndex] << 20) | startTimeIndex;
        Arrays.sort(keys);
        int[] ends = new int[startTimeLength];
        int[] memo = new int[startTimeLength + 1];
        for (int startTimeIndex = 0; startTimeIndex < startTimeLength; startTimeIndex++) {
            int idx = (int) (keys[startTimeIndex] & 0xFFFFF);
            ends[startTimeIndex] = endTime[idx];
            // Start time of the current job.
            int sum = startTime[idx];
            // Binary search for the number of earlier jobs finishing by the start time.
            int low = 0, high = startTimeIndex;
            while (low < high) {
                int mid = (low + high) >>> 1;
                if (ends[mid] <= sum) low = mid + 1;
                else high = mid;
            }
            // Either take this job (plus best compatible profit) or skip it.
            int take = memo[low] + profit[idx];
            memo[startTimeIndex + 1] = Math.max(memo[startTimeIndex], take);
        }
        return memo[startTimeLength];
    }
}
