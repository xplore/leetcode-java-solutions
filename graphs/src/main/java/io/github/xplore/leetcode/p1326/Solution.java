package io.github.xplore.leetcode.p1326;

import java.util.*;
import java.math.*;

// Approach: greedy interval cover. reach[i] = furthest right end of any tap whose range starts at i; sweep left to right, opening a new tap only when the current coverage ends.
// Time: O(n), Space: O(n).
public class Solution {
    public int minTaps(int count, int[] ranges) {
        // reach[left] = furthest point covered by a tap whose range starts at left.
        int[] reach = new int[count + 1];
        for (int index = 0; index <= count; index++) {
            int left = Math.max(0, index - ranges[index]);
            int right = Math.min(count, index + ranges[index]);
            if (right > reach[left]) reach[left] = right;
        }
        int taps = 0, curEnd = 0, far = 0;
        for (int index = 0; index <= count; index++) {
            // A gap at this position: it cannot be watered.
            if (index > far) return -1;
            // Current coverage ended: open the tap that reaches furthest so far.
            if (index > curEnd) {
                taps++;
                curEnd = far;
            }
            if (reach[index] > far) far = reach[index];
            if (curEnd >= count) break;
        }
        // Final tap needed if coverage still falls short but the best reach is enough.
        if (curEnd < count) {
            if (far >= count) {
                taps++;
            } else {
                return -1;
            }
        }
        return taps;
    }
}
