package io.github.xplore.leetcode.p0391;

import java.util.*;
import java.math.*;

// Approach: the rectangles form a perfect rectangle iff the total area equals the bounding box area and
// only the four outer corners appear an odd number of times (toggled in a set).
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        long area = 0;
        // Corners that appear an odd number of times stay in the set.
        Set<Long> corners = new HashSet<>();
        for (int[] rectangle : rectangles) {
            minX = Math.min(minX, rectangle[0]);
            minY = Math.min(minY, rectangle[1]);
            maxX = Math.max(maxX, rectangle[2]);
            maxY = Math.max(maxY, rectangle[3]);
            area += ((long) rectangle[2] - rectangle[0]) * ((long) rectangle[3] - rectangle[1]);
            toggle(corners, rectangle[0], rectangle[1]);
            toggle(corners, rectangle[0], rectangle[3]);
            toggle(corners, rectangle[2], rectangle[1]);
            toggle(corners, rectangle[2], rectangle[3]);
        }
        // Area must match and exactly the 4 bounding-box corners must remain.
        return area == ((long) maxX - minX) * ((long) maxY - minY)
                && corners.size() == 4
                && corners.contains(key(minX, minY)) && corners.contains(key(minX, maxY))
                && corners.contains(key(maxX, minY)) && corners.contains(key(maxX, maxY));
    }
    private long key(int xCoordinate, int yCoordinate) {
        return ((long) xCoordinate << 32) | (yCoordinate & 0xffffffffL);
    }
    private void toggle(Set<Long> corners, int xCoordinate, int yCoordinate) {
        long point = key(xCoordinate, yCoordinate);
        if (!corners.add(point)) corners.remove(point);
    }
}
