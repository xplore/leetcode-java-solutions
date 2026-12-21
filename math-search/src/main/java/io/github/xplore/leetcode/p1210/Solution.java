package io.github.xplore.leetcode.p1210;

import java.util.*;
import java.math.*;

// Approach: BFS over states (head cell, orientation). Moves: slide right/down, or rotate when the 2x2 block is free.
// State id = cell*2 + orientation (0 horizontal, 1 vertical).
// Time: O(n^2), Space: O(n^2).
import java.util.*;

public class Solution {
    public int minimumMoves(int[][] grid) {
        int rowCount = grid.length;
        int total = rowCount * rowCount * 2;
        int[] dist = new int[total];
        Arrays.fill(dist, -1);
        int[] queue = new int[total];
        int queueHead = 0, queueTail = 0;
        dist[0] = 0;
        queue[queueTail++] = 0;
        // Target state: horizontal snake at the bottom-right corner.
        int target = ((rowCount - 1) * rowCount + (rowCount - 2)) * 2;
        while (queueHead < queueTail) {
            int sum = queue[queueHead++];
            if (sum == target) return dist[sum];
            // Decode the state: orientation, head cell, row and column.
            int other = sum & 1;
            int cell = sum >> 1;
            int row = cell / rowCount, column = cell % rowCount;
            int distance = dist[sum] + 1;
            // Horizontal snake: move right, move down, or rotate to vertical.
            if (other == 0) {
                if (column + 2 < rowCount && grid[row][column + 2] == 0) {
                    int otherTarget = (row * rowCount + column + 1) * 2;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                }
                if (row + 1 < rowCount && grid[row + 1][column] == 0 && grid[row + 1][column + 1] == 0) {
                    int otherTarget = ((row + 1) * rowCount + column) * 2;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                    otherTarget = cell * 2 + 1;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                }
            // Vertical snake: move down, move right, or rotate to horizontal.
            } else {
                if (row + 2 < rowCount && grid[row + 2][column] == 0) {
                    int otherTarget = ((row + 1) * rowCount + column) * 2 + 1;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                }
                if (column + 1 < rowCount && grid[row][column + 1] == 0 && grid[row + 1][column + 1] == 0) {
                    int otherTarget = (row * rowCount + column + 1) * 2 + 1;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                    otherTarget = cell * 2;
                    if (dist[otherTarget] < 0) { dist[otherTarget] = distance; queue[queueTail++] = otherTarget; }
                }
            }
        }
        return -1;
    }
}
