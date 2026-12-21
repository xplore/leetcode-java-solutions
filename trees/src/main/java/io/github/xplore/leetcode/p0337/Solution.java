package io.github.xplore.leetcode.p0337;

import java.util.*;
import java.math.*;

// Approach: tree DP returning two values per node: best loot when the node is skipped / taken.
// Time: O(n), Space: O(h).
public class Solution {
    public int rob(TreeNode root) {
        int[] result = best(root);
        return Math.max(result[0], result[1]);
    }
    private int[] best(TreeNode node) {
        if (node == null) return new int[2];
        int[] left = best(node.left), right = best(node.right);
        // Skip this node: children may be robbed or not, whichever is better.
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        // Take this node: children must be skipped.
        int take = node.val + left[0] + right[0];
        return new int[]{skip, take};
    }
}
