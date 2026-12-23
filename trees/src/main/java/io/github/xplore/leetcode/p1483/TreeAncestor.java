package io.github.xplore.leetcode.p1483;

import java.util.*;
import java.math.*;

// Approach: Binary lifting. ancestors[level][node] holds the 2^level-th ancestor of node (or -1).
// A query for k steps follows the set bits of k, jumping 2^level for each one.
// Time: O(n log n) to build and O(log k) per query, Space: O(n log n)
public class TreeAncestor {
    private final int[][] ancestors;
    private final int levelCount;

    public TreeAncestor(int n, int[] parent) {
        int nodeCount = n;
        // enough levels so that any k below nodeCount can be written in binary
        int levels = 1;
        while ((1 << levels) < nodeCount) {
            levels++;
        }
        levelCount = levels;
        ancestors = new int[levelCount][];
        // level 0 is the direct parent
        ancestors[0] = parent.clone();
        // the 2^level-th ancestor is the 2^(level-1)-th ancestor of the 2^(level-1)-th ancestor
        for (int level = 1; level < levelCount; level++) {
            ancestors[level] = new int[nodeCount];
            for (int node = 0; node < nodeCount; node++) {
                int halfwayNode = ancestors[level - 1][node];
                ancestors[level][node] = halfwayNode < 0 ? -1 : ancestors[level - 1][halfwayNode];
            }
        }
    }

    public int getKthAncestor(int node, int k) {
        // asking for more steps than the tree is deep
        if (k >= (1 << levelCount)) {
            return -1;
        }
        int currentNode = node;
        // jump along each set bit of k
        for (int level = 0; level < levelCount && currentNode >= 0; level++) {
            if (((k >> level) & 1) == 1) {
                currentNode = ancestors[level][currentNode];
            }
        }
        return currentNode;
    }
}
