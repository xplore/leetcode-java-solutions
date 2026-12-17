package io.github.xplore.leetcode.p1095;

import java.util.*;
import java.math.*;

public class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int lo = 0, hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        int peak = lo;
        lo = 0;
        hi = peak;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (mountainArr.get(mid) < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        if (mountainArr.get(lo) == target) {
            return lo;
        }
        lo = peak + 1;
        hi = n - 1;
        if (lo > hi) {
            return -1;
        }
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (mountainArr.get(mid) > target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return mountainArr.get(lo) == target ? lo : -1;
    }
}
