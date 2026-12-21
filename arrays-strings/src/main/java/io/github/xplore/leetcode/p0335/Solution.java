package io.github.xplore.leetcode.p0335;

import java.util.*;
import java.math.*;

// Approach: check the three possible crossing patterns of the current segment with earlier segments (4, 5 or 6 steps back).
// Time: O(n), Space: O(1).
public class Solution {
    public boolean isSelfCrossing(int[] distance) {
        for (int distanceIndex = 3; distanceIndex < distance.length; distanceIndex++) {
            // Crosses the segment 3 steps back.
            if (distance[distanceIndex] >= distance[distanceIndex - 2] && distance[distanceIndex - 1] <= distance[distanceIndex - 3]) return true;
            // Touches the segment 4 steps back.
            if (distanceIndex >= 4 && distance[distanceIndex - 1] == distance[distanceIndex - 3]
                    && (long) distance[distanceIndex] + distance[distanceIndex - 4] >= distance[distanceIndex - 2]) return true;
            // Crosses the segment 5 steps back.
            if (distanceIndex >= 5 && distance[distanceIndex - 2] >= distance[distanceIndex - 4]
                    && (long) distance[distanceIndex] + distance[distanceIndex - 4] >= distance[distanceIndex - 2]
                    && distance[distanceIndex - 1] <= distance[distanceIndex - 3]
                    && (long) distance[distanceIndex - 1] + distance[distanceIndex - 5] >= distance[distanceIndex - 3]) return true;
        }
        return false;
    }
}
