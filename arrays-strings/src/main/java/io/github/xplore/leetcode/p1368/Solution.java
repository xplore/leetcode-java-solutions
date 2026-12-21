package io.github.xplore.leetcode.p1368;

import java.util.*;
import java.math.*;

// Approach: 0-1 BFS (deque): following the arrow costs 0 (push front), changing it costs 1 (push back); the answer is the distance to the bottom-right cell.
// Time: O(m*n), Space: O(m*n).
public class Solution {
    public int minCost(int[][] grid) {
        int rowCount = grid.length, columnCount = grid[0].length, size = rowCount * columnCount;
        int[] dist = new int[size];
        java.util.Arrays.fill(dist, Integer.MAX_VALUE);
        // Deque stored in an array with room on both sides.
        int[] deque = new int[8 * size + 8];
        int head = 4 * size + 4, tail = head;
        deque[tail++] = 0;
        dist[0] = 0;
        int[] rowOffsets = {0, 0, 1, -1}, columnOffsets = {1, -1, 0, 0};
        while (head < tail) {
            int fromNode = deque[head++];
            int row = fromNode / columnCount, column = fromNode % columnCount;
            int currentDistance = dist[fromNode];
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + rowOffsets[direction], nextColumn = column + columnOffsets[direction];
                if (nextRow < 0 || nextColumn < 0 || nextRow >= rowCount || nextColumn >= columnCount) continue;
                // Cost 0 if the cell's arrow already points this way, else 1.
                int width = grid[row][column] == direction + 1 ? 0 : 1;
                int toNode = nextRow * columnCount + nextColumn;
                if (currentDistance + width < dist[toNode]) {
                    dist[toNode] = currentDistance + width;
                    // Zero-cost edges go to the front, others to the back.
                    if (width == 0) deque[--head] = toNode;
                    else deque[tail++] = toNode;
                }
            }
        }
        return dist[size - 1];
    }
}
