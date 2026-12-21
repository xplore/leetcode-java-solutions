package io.github.xplore.leetcode.p0850;

import java.util.*;
import java.math.*;

// Approach: sweep line over x with a segment tree on compressed y coordinates; each tree node tracks the covered length.
// Area = sum over x strips of (covered y length * strip width).
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    private int[] cnt;
    private long[] len;
    private int[] ys;

    public int rectangleArea(int[][] rectangles) {
        int rectangleCount = rectangles.length;
        // Compress y coordinates.
        int[] yCoordinates = new int[2 * rectangleCount];
        for (int rectangleIndex = 0; rectangleIndex < rectangleCount; rectangleIndex++) {
            yCoordinates[2 * rectangleIndex] = rectangles[rectangleIndex][1];
            yCoordinates[2 * rectangleIndex + 1] = rectangles[rectangleIndex][3];
        }
        Arrays.sort(yCoordinates);
        int middle = 0;
        for (int yvIndex = 0; yvIndex < yCoordinates.length; yvIndex++) if (yvIndex == 0 || yCoordinates[yvIndex] != yCoordinates[yvIndex - 1]) yCoordinates[middle++] = yCoordinates[yvIndex];
        ys = Arrays.copyOf(yCoordinates, middle);
        // Events: rectangle left edge adds coverage (+1), right edge removes it (-1).
        int[][] events = new int[2 * rectangleCount][];
        for (int rectangleIndex = 0; rectangleIndex < rectangleCount; rectangleIndex++) {
            int[] values = rectangles[rectangleIndex];
            events[2 * rectangleIndex] = new int[]{values[0], 1, values[1], values[3]};
            events[2 * rectangleIndex + 1] = new int[]{values[2], -1, values[1], values[3]};
        }
        Arrays.sort(events, (first, second) -> Integer.compare(first[0], second[0]));
        cnt = new int[4 * middle];
        len = new long[4 * middle];
        final long MOD = 1_000_000_007L;
        long area = 0;
        int prevX = events[0][0];
        // Add the strip area since the previous event.
        for (int[] event : events) {
            area = (area + (len[1] % MOD) * (event[0] - prevX)) % MOD;
            prevX = event[0];
            int low = Arrays.binarySearch(ys, event[2]);
            int high = Arrays.binarySearch(ys, event[3]);
            update(1, 0, middle - 1, low, high, event[1]);
        }
        return (int) area;
    }

    // segment i covers ys[i]..ys[i+1]; update elementary segments lo..hi-1
    // Add 'delta' to the elementary segments covering [low, high).
    private void update(int node, int left, int right, int low, int high, int toNode) {
        if (high <= left || right + 1 <= low) return;
        if (low <= left && right + 1 <= high) {
            cnt[node] += toNode;
        } else {
            int mid = (left + right) >>> 1;
            update(node * 2, left, mid, low, high, toNode);
            update(node * 2 + 1, mid + 1, right, low, high, toNode);
        }
        // Covered length of this node: full if covered, otherwise the sum of its children.
        if (cnt[node] > 0) {
            len[node] = ys[Math.min(right + 1, ys.length - 1)] - ys[left];
        } else if (left == right) {
            len[node] = 0;
        } else {
            len[node] = len[node * 2] + len[node * 2 + 1];
        }
    }
}
