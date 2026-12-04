package io.github.xplore.leetcode.p0391;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE;
        long area = 0;
        Set<Long> corners = new HashSet<>();
        for (int[] r : rectangles) {
            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);
            area += ((long) r[2] - r[0]) * ((long) r[3] - r[1]);
            toggle(corners, r[0], r[1]);
            toggle(corners, r[0], r[3]);
            toggle(corners, r[2], r[1]);
            toggle(corners, r[2], r[3]);
        }
        return area == ((long) maxX - minX) * ((long) maxY - minY)
                && corners.size() == 4
                && corners.contains(key(minX, minY)) && corners.contains(key(minX, maxY))
                && corners.contains(key(maxX, minY)) && corners.contains(key(maxX, maxY));
    }
    private long key(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
    }
    private void toggle(Set<Long> corners, int x, int y) {
        long point = key(x, y);
        if (!corners.add(point)) corners.remove(point);
    }
}
