package io.github.xplore.leetcode.p0114;

import java.util.*;
import java.math.*;

// Approach: for each node with a left child, find the rightmost node of the left subtree,
// attach the original right subtree there, then move the left subtree to the right.
// Time: O(n), Space: O(1).
public class Solution {
    public void flatten(TreeNode root) {
        for (TreeNode node = root; node != null; node = node.right) {
            if (node.left == null) continue;
            // The rightmost node of the left subtree will be followed by the old right subtree.
            TreeNode predecessor = node.left;
            while (predecessor.right != null) predecessor = predecessor.right;
            // Splice: old right subtree goes after the left subtree, which becomes the right child.
            predecessor.right = node.right;
            node.right = node.left;
            node.left = null;
        }
    }
}
