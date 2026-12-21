package io.github.xplore.leetcode.p1377;

import java.util.*;
import java.math.*;

// Approach: DFS from node 1 on the tree: at each step the frog picks one unvisited child uniformly, so the probability divides by the number of children. It stops early if time runs out or it is at a leaf.
// Time: O(n), Space: O(n).
public class Solution {
    private int[] head, nxt, to;
    private int target;

    public double frogPosition(int count, int[][] edges, int otherTarget, int target) {
        this.target = target;
        // Adjacency list in arrays (head / next / to).
        head = new int[count + 1];
        java.util.Arrays.fill(head, -1);
        nxt = new int[2 * edges.length];
        to = new int[2 * edges.length];
        int otherCount = 0;
        for (int[] edge : edges) {
            to[otherCount] = edge[1]; nxt[otherCount] = head[edge[0]]; head[edge[0]] = otherCount++;
            to[otherCount] = edge[0]; nxt[otherCount] = head[edge[1]]; head[edge[1]] = otherCount++;
        }
        return dfs(1, 0, otherTarget);
    }

    private double dfs(int fromNode, int parent, int otherTarget) {
        // Count unvisited children.
        int children = 0;
        for (int element = head[fromNode]; element != -1; element = nxt[element]) if (to[element] != parent) children++;
        // Time is up or no more moves: the frog is here only if this is the target.
        if (otherTarget == 0 || children == 0) return fromNode == target ? 1.0 : 0.0;
        for (int element = head[fromNode]; element != -1; element = nxt[element]) {
            int toNode = to[element];
            if (toNode == parent) continue;
            double ratio = dfs(toNode, fromNode, otherTarget - 1);
            // Probability of reaching the target through this child, split among the children.
            if (ratio > 0) return ratio / children;
        }
        return 0.0;
    }
}
