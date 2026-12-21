package io.github.xplore.leetcode.p0871;

import java.util.*;
import java.math.*;

// Approach: greedy with a max-heap. Drive as far as possible; when the fuel runs out, retroactively refuel at the passed station with the most fuel.
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        long reach = startFuel;
        int stops = 0, index = 0, stationCount = stations.length;
        while (reach < target) {
            // Add all stations reachable with the current range.
            while (index < stationCount && stations[index][0] <= reach) heap.add(stations[index++][1]);
            // No station to refuel at: stuck.
            if (heap.isEmpty()) return -1;
            // Use the largest fuel amount among the passed stations.
            reach += heap.poll();
            stops++;
        }
        return stops;
    }
}
