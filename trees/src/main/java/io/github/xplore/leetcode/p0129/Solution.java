package io.github.xplore.leetcode.p0129;

import java.util.*;
import java.math.*;

// Approach: DFS carrying the number formed so far (prefix * 10 + digit); sum the values at the leaves.
// Time: O(n), Space: O(h).
public class Solution {
    public int sumNumbers(TreeNode root) {
        return sum(root, 0);
    }
    private int sum(TreeNode node, int prefix) {
        if (node == null) return 0;
        int value = prefix * 10 + node.val;
        // Leaf: the number is complete.
        if (node.left == null && node.right == null) return value;
        return sum(node.left, value) + sum(node.right, value);
    }
}
