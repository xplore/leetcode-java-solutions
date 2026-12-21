package io.github.xplore.leetcode.p0834;

import java.util.*;
import java.math.*;

// Approach: rerooting. First BFS gives parent, depth and the BFS order; subtree sizes are accumulated from the leaves up;
// then answers for children derive from the parent's answer: ans[child] = ans[parent] - size[child] + (n - size[child]).
// Time: O(n), Space: O(n).
public class Solution {
    public int[] sumOfDistancesInTree(int nodeCount, int[][] edges) {
        int[] head = new int[nodeCount];
        java.util.Arrays.fill(head, -1);
        // Adjacency list in arrays (head/nxt).
        int[] nxt = new int[2 * (nodeCount - 1)];
        int[] edgeTargets = new int[2 * (nodeCount - 1)];
        int element = 0;
        for (int[] edge : edges) {
            edgeTargets[element] = edge[1];
            nxt[element] = head[edge[0]];
            head[edge[0]] = element++;
            edgeTargets[element] = edge[0];
            nxt[element] = head[edge[1]];
            head[edge[1]] = element++;
        }
        int[] order = new int[nodeCount];
        int[] parent = new int[nodeCount];
        int[] depth = new int[nodeCount];
        parent[0] = -1;
        int queueHead = 0, queueTail = 0;
        order[queueTail++] = 0;
        long sumDepth = 0;
        // BFS from node 0, recording parents and depths.
        while (queueHead < queueTail) {
            int fromNode = order[queueHead++];
            sumDepth += depth[fromNode];
            for (int index = head[fromNode]; index != -1; index = nxt[index]) {
                int toNode = edgeTargets[index];
                if (toNode != parent[fromNode]) {
                    parent[toNode] = fromNode;
                    depth[toNode] = depth[fromNode] + 1;
                    order[queueTail++] = toNode;
                }
            }
        }
        int[] cnt = new int[nodeCount];
        java.util.Arrays.fill(cnt, 1);
        // Subtree sizes, children before parents (reverse BFS order).
        for (int index = nodeCount - 1; index > 0; index--) {
            int fromNode = order[index];
            cnt[parent[fromNode]] += cnt[fromNode];
        }
        int[] ans = new int[nodeCount];
        ans[0] = (int) sumDepth;
        // Reroot: moving from parent to child brings size[child] nodes closer and the rest farther.
        for (int index = 1; index < nodeCount; index++) {
            int fromNode = order[index];
            ans[fromNode] = ans[parent[fromNode]] - cnt[fromNode] + (nodeCount - cnt[fromNode]);
        }
        return ans;
    }
}
