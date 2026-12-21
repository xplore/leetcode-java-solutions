package io.github.xplore.leetcode.p0134;

import java.util.*;
import java.math.*;

// Approach: greedy single pass.
// If total fuel >= total cost a solution exists; the start is the station right after the last point where the tank ran negative.
// Time: O(n), Space: O(1).
public class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, tank = 0, start = 0;
        for (int gasIndex = 0; gasIndex < gas.length; gasIndex++) {
            int difference = gas[gasIndex] - cost[gasIndex];
            total += difference;
            tank += difference;
            // Tank went negative: no start before this point works, restart from the next station.
            if (tank < 0) {
                start = gasIndex + 1;
                tank = 0;
            }
        }
        return total >= 0 ? start : -1;
    }
}
