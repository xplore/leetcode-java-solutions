package io.github.xplore.leetcode.p3373;

import java.util.*;
import java.math.*;

// Approach: Each tree is bipartite; a node reaches same-colour nodes of its own tree at even distance.
// Answer = size of own colour class in tree 1 + the larger colour class of tree 2 (attach via an odd-distance side).
// Time: O(n + m), Space: O(n + m)
public class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        int firstNodeCount = edges1.length + 1;
        int secondNodeCount = edges2.length + 1;

        // Colour both trees and count the size of each colour class
        byte[] firstColors = new byte[firstNodeCount];
        int firstZeroCount = colorTree(edges1, firstNodeCount, firstColors);
        byte[] secondColors = new byte[secondNodeCount];
        int secondZeroCount = colorTree(edges2, secondNodeCount, secondColors);

        // Best choice in tree 2 is the larger colour class
        int bestSecondCount = Math.max(secondZeroCount, secondNodeCount - secondZeroCount);

        // Combine own-colour count in tree 1 with the best count from tree 2
        int[] answer = new int[firstNodeCount];
        for (int node = 0; node < firstNodeCount; node++) {
            int sameColorCount = firstColors[node] == 0 ? firstZeroCount : firstNodeCount - firstZeroCount;
            answer[node] = sameColorCount + bestSecondCount;
        }
        return answer;
    }

    // Fills colors with 0/1 by depth parity (iterative BFS) and returns how many nodes got colour 0
    private int colorTree(int[][] edges, int nodeCount, byte[] colors) {
        // Build compressed adjacency lists
        int[] offsets = new int[nodeCount + 1];
        for (int[] edge : edges) {
            offsets[edge[0] + 1]++;
            offsets[edge[1] + 1]++;
        }
        for (int node = 0; node < nodeCount; node++) {
            offsets[node + 1] += offsets[node];
        }
        int[] fillPosition = new int[nodeCount];
        int[] neighbors = new int[edges.length * 2];
        for (int[] edge : edges) {
            neighbors[offsets[edge[0]] + fillPosition[edge[0]]++] = edge[1];
            neighbors[offsets[edge[1]] + fillPosition[edge[1]]++] = edge[0];
        }

        // BFS from node 0, colour flips on each step; parent tracked via colour of visited marker
        int[] queue = new int[nodeCount];
        boolean[] visited = new boolean[nodeCount];
        int head = 0;
        int tail = 0;
        queue[tail++] = 0;
        visited[0] = true;
        int zeroCount = 0;
        while (head < tail) {
            int current = queue[head++];
            if (colors[current] == 0) {
                zeroCount++;
            }
            for (int edgeIndex = offsets[current]; edgeIndex < offsets[current + 1]; edgeIndex++) {
                int next = neighbors[edgeIndex];
                if (!visited[next]) {
                    visited[next] = true;
                    colors[next] = (byte) (1 - colors[current]);
                    queue[tail++] = next;
                }
            }
        }
        return zeroCount;
    }
}
