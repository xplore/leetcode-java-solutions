package io.github.xplore.leetcode.p0968;

import java.util.*;
import java.math.*;

// Approach: greedy post-order DFS with three node states: 0 = not covered, 1 = covered (no camera), 2 = has a camera.
// Place a camera on a node when a child is not covered.
// Time: O(n), Space: O(h).
public class Solution {
    private int cameras;

    // 0: not covered, 1: covered without camera, 2: has camera
    private int dfs(TreeNode node) {
        // A missing child counts as covered.
        if (node == null) return 1;
        int left = dfs(node.left);
        int right = dfs(node.right);
        // A child needs coverage: put a camera here.
        if (left == 0 || right == 0) {
            cameras++;
            return 2;
        }
        // Covered by a child's camera, otherwise this node needs coverage from its parent.
        return (left == 2 || right == 2) ? 1 : 0;
    }

    public int minCameraCover(TreeNode root) {
        cameras = 0;
        if (dfs(root) == 0) cameras++;
        return cameras;
    }
}
