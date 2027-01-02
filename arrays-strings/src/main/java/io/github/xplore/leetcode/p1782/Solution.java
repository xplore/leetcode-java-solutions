package io.github.xplore.leetcode.p1782;

import java.util.*;
import java.math.*;

// Approach: Sort node degrees and count pairs with degreeSum > query via two pointers.
// Then fix pairs that share edges: for each connected pair, subtract its shared edge count and correct the count.
// Time: O(E log E + Q * N), Space: O(N + E)
import java.util.Arrays;

public class Solution {
    public int[] countPairs(int n, int[][] edges, int[] queries) {
        int nodeCount = n;
        int edgeCount = edges.length;

        // Degree of every node (1-indexed nodes).
        int[] degree = new int[nodeCount + 1];
        // Encode every edge as a single long key (smaller node, larger node) to count multi-edges.
        long[] edgeKeys = new long[edgeCount];
        for (int edgeIndex = 0; edgeIndex < edgeCount; edgeIndex++) {
            int firstNode = edges[edgeIndex][0];
            int secondNode = edges[edgeIndex][1];
            degree[firstNode]++;
            degree[secondNode]++;
            int smallNode = Math.min(firstNode, secondNode);
            int largeNode = Math.max(firstNode, secondNode);
            edgeKeys[edgeIndex] = (long) smallNode * (nodeCount + 1) + largeNode;
        }
        Arrays.sort(edgeKeys);

        // Sorted copy of degrees (skip index 0).
        int[] sortedDegree = Arrays.copyOfRange(degree, 1, nodeCount + 1);
        Arrays.sort(sortedDegree);

        int[] answers = new int[queries.length];
        for (int queryIndex = 0; queryIndex < queries.length; queryIndex++) {
            int limit = queries[queryIndex];

            // Two pointers: count pairs (low < high) in sorted order with degree sum > limit.
            int pairCount = 0;
            int low = 0;
            int high = nodeCount - 1;
            while (low < high) {
                if (sortedDegree[low] + sortedDegree[high] > limit) {
                    // Every index from low to high-1 pairs with high.
                    pairCount += high - low;
                    high--;
                } else {
                    low++;
                }
            }

            // Walk groups of identical edge keys; shared edges are counted twice in degree sums.
            int groupStart = 0;
            while (groupStart < edgeCount) {
                int groupEnd = groupStart;
                while (groupEnd < edgeCount && edgeKeys[groupEnd] == edgeKeys[groupStart]) {
                    groupEnd++;
                }
                int sharedEdges = groupEnd - groupStart;
                int smallNode = (int) (edgeKeys[groupStart] / (nodeCount + 1));
                int largeNode = (int) (edgeKeys[groupStart] % (nodeCount + 1));
                int degreeSum = degree[smallNode] + degree[largeNode];
                // Pair was counted but real incident count is not above the limit.
                if (degreeSum > limit && degreeSum - sharedEdges <= limit) {
                    pairCount--;
                }
                groupStart = groupEnd;
            }
            answers[queryIndex] = pairCount;
        }
        return answers;
    }
}
