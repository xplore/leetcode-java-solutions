package io.github.xplore.leetcode.p0847;

import java.util.*;
import java.math.*;

// Approach: BFS over states (set of visited nodes as a bitmask, current node); start from every node at once.
// The first time a state has all nodes visited gives the shortest path length.
// Time: O(2^n * n^2), Space: O(2^n * n).
public class Solution {
    public int shortestPathLength(int[][] graph) {
        int rowCount = graph.length;
        if (rowCount == 1) return 0;
        int full = (1 << rowCount) - 1;
        boolean[][] seen = new boolean[1 << rowCount][rowCount];
        int[] queue = new int[(1 << rowCount) * rowCount];
        int head = 0, tail = 0;
        // Start from every node with only itself visited.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            seen[1 << rowIndex][rowIndex] = true;
            queue[tail++] = ((1 << rowIndex) << 4) | rowIndex;
        }
        int dist = 0;
        while (head < tail) {
            dist++;
            int end = tail;
            while (head < end) {
                int cur = queue[head++];
                // Unpack the node (low 4 bits) and the visited mask.
                int fromNode = cur & 15, mask = cur >> 4;
                for (int toNode : graph[fromNode]) {
                    int nextMask = mask | (1 << toNode);
                    // All nodes visited.
                    if (nextMask == full) return dist;
                    if (!seen[nextMask][toNode]) {
                        seen[nextMask][toNode] = true;
                        queue[tail++] = (nextMask << 4) | toNode;
                    }
                }
            }
        }
        return -1;
    }
}
