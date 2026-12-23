package io.github.xplore.leetcode.p1489;

import java.util.*;
import java.math.*;

// Approach: Kruskal gives the MST weight. An edge is critical if building the MST without it is heavier (or impossible).
// A non-critical edge is pseudo-critical if forcing it into the tree still reaches the MST weight.
// Time: O(E^2 * alpha(V)), Space: O(V + E)
import java.util.*;

public class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int vertexCount = n;
        int edgeCount = edges.length;
        // edge ids ordered by weight
        Integer[] sortedEdgeIds = new Integer[edgeCount];
        for (int edgeId = 0; edgeId < edgeCount; edgeId++) {
            sortedEdgeIds[edgeId] = edgeId;
        }
        Arrays.sort(sortedEdgeIds, (firstId, secondId) -> edges[firstId][2] - edges[secondId][2]);
        int[] component = new int[vertexCount];
        // weight of the plain MST
        int baseWeight = buildTree(vertexCount, edges, sortedEdgeIds, component, -1, -1);
        List<Integer> criticalEdges = new ArrayList<>();
        List<Integer> pseudoCriticalEdges = new ArrayList<>();
        for (int edgeId = 0; edgeId < edgeCount; edgeId++) {
            // dropping the edge makes the tree heavier or disconnected: critical
            int weightWithout = buildTree(vertexCount, edges, sortedEdgeIds, component, edgeId, -1);
            if (weightWithout > baseWeight) {
                criticalEdges.add(edgeId);
            } else {
                // forcing the edge in still gives an MST: pseudo-critical
                int weightWith = buildTree(vertexCount, edges, sortedEdgeIds, component, -1, edgeId);
                if (weightWith == baseWeight) {
                    pseudoCriticalEdges.add(edgeId);
                }
            }
        }
        return Arrays.asList(criticalEdges, pseudoCriticalEdges);
    }

    // Kruskal that can skip one edge and force another; returns MAX_VALUE when the graph is not connected
    private int buildTree(int vertexCount, int[][] edges, Integer[] sortedEdgeIds, int[] component,
                          int skippedEdge, int forcedEdge) {
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            component[vertex] = vertex;
        }
        int totalWeight = 0;
        int joinedCount = 0;
        if (forcedEdge >= 0) {
            union(component, edges[forcedEdge][0], edges[forcedEdge][1]);
            totalWeight += edges[forcedEdge][2];
            joinedCount++;
        }
        for (int edgeId : sortedEdgeIds) {
            if (edgeId == skippedEdge) {
                continue;
            }
            if (union(component, edges[edgeId][0], edges[edgeId][1])) {
                totalWeight += edges[edgeId][2];
                joinedCount++;
            }
        }
        return joinedCount == vertexCount - 1 ? totalWeight : Integer.MAX_VALUE;
    }

    // merge two components; false when already connected
    private boolean union(int[] component, int firstVertex, int secondVertex) {
        int firstRoot = findRoot(component, firstVertex);
        int secondRoot = findRoot(component, secondVertex);
        if (firstRoot == secondRoot) {
            return false;
        }
        component[firstRoot] = secondRoot;
        return true;
    }

    private int findRoot(int[] component, int vertex) {
        int current = vertex;
        while (component[current] != current) {
            component[current] = component[component[current]];
            current = component[current];
        }
        return current;
    }
}
