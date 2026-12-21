package io.github.xplore.leetcode.p0236;

import java.util.*;
import java.math.*;

// Approach: post-order recursion.
// If both subtrees return a node, the current node is the LCA; otherwise pass up whichever side found one.
// Time: O(n), Space: O(h).
public class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode firstNode, TreeNode secondNode) {
        // Found one of the targets (or a null leaf).
        if (root == null || root == firstNode || root == secondNode) return root;
        TreeNode left = lowestCommonAncestor(root.left, firstNode, secondNode);
        TreeNode right = lowestCommonAncestor(root.right, firstNode, secondNode);
        // Targets in different subtrees: this node is the LCA.
        if (left != null && right != null) return root;
        return left == null ? right : left;
    }
}
