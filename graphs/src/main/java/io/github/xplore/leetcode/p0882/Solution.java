package io.github.xplore.leetcode.p0882;

import java.util.*;
import java.math.*;

// Approach: Dijkstra from node 0 with edge weight (subdivisions + 1), limited to maxMoves.
// Then count reached original nodes plus, for each edge, the subdivided nodes reachable from both ends (capped by the edge's size).
// Time: O((V + E) log V), Space: O(V + E).
import java.util.*;

public class Solution {
    public int reachableNodes(int[][] edges, int maxMoves, int nodeCount) {
        int edgeCount = edges.length;
        int[] head = new int[nodeCount];
        Arrays.fill(head, -1);
        // Adjacency list in arrays: edge targets and subdivision counts.
        int[] nxt = new int[2 * edgeCount], edgeTargets = new int[2 * edgeCount], cnt = new int[2 * edgeCount];
        int element = 0;
        for (int[] edge : edges) {
            edgeTargets[element] = edge[1]; cnt[element] = edge[2]; nxt[element] = head[edge[0]]; head[edge[0]] = element++;
            edgeTargets[element] = edge[0]; cnt[element] = edge[2]; nxt[element] = head[edge[1]]; head[edge[1]] = element++;
        }
        int[] dist = new int[nodeCount];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<int[]> heap = new PriorityQueue<>((first, second) -> Integer.compare(first[0], second[0]));
        heap.add(new int[]{0, 0});
        // Dijkstra with a min-heap of (distance, node).
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int distance = cur[0], fromNode = cur[1];
            if (distance > dist[fromNode]) continue;
            for (int index = head[fromNode]; index != -1; index = nxt[index]) {
                long newDistance = (long) distance + cnt[index] + 1;
                if (newDistance <= maxMoves && newDistance < dist[edgeTargets[index]]) {
                    dist[edgeTargets[index]] = (int) newDistance;
                    heap.add(new int[]{(int) newDistance, edgeTargets[index]});
                }
            }
        }
        // Count original nodes within reach.
        int res = 0;
        for (int index = 0; index < nodeCount; index++) if (dist[index] <= maxMoves) res++;
        // Add subdivision nodes reachable from either end of each edge.
        for (int[] edge : edges) {
            int first = dist[edge[0]] <= maxMoves ? maxMoves - dist[edge[0]] : 0;
            int second = dist[edge[1]] <= maxMoves ? maxMoves - dist[edge[1]] : 0;
            res += Math.min(edge[2], first + second);
        }
        return res;
    }
}
