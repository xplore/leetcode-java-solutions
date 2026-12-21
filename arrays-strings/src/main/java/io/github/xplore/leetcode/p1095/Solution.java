package io.github.xplore.leetcode.p1095;

import java.util.*;
import java.math.*;

// Approach: three binary searches: find the peak, then search the increasing side, then the decreasing side. Each search uses few get() calls.
// Time: O(log n), Space: O(1).
public class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int mountainArrLength = mountainArr.length();
        int low = 0, high = mountainArrLength - 1;
        // Find the peak: go right while values are still rising.
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        int peak = low;
        // Search the ascending part for the target (lowest index wins).
        low = 0;
        high = peak;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (mountainArr.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        if (mountainArr.get(low) == target) {
            return low;
        }
        // Not found on the left: search the descending part.
        low = peak + 1;
        high = mountainArrLength - 1;
        if (low > high) {
            return -1;
        }
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (mountainArr.get(mid) > target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return mountainArr.get(low) == target ? low : -1;
    }
}
