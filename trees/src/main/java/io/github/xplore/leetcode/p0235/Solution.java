package io.github.xplore.leetcode.p0235;

import java.util.*;
import java.math.*;

// Approach: walk down from the root; the first node whose value lies between the two targets is the LCA (BST ordering).
// Time: O(h), Space: O(1).
public class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode firstNode, TreeNode secondNode) {
        int lower = Math.min(firstNode.val, secondNode.val), upper = Math.max(firstNode.val, secondNode.val);
        while (root != null) {
            // Both targets are larger: go right.
            if (root.val < lower) root = root.right;
            // Both targets are smaller: go left.
            else if (root.val > upper) root = root.left;
            else return root;
        }
        return null;
    }
}
