package io.github.xplore.leetcode.p0871;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        long reach = startFuel;
        int stops = 0, i = 0, n = stations.length;
        while (reach < target) {
            while (i < n && stations[i][0] <= reach) pq.add(stations[i++][1]);
            if (pq.isEmpty()) return -1;
            reach += pq.poll();
            stops++;
        }
        return stops;
    }
}
