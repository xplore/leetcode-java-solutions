package io.github.xplore.leetcode.p0222;

import java.util.*;
import java.math.*;

// Approach: compare left and right subtree heights.
// If equal, the left subtree is perfect (2^h nodes) and we continue right; otherwise the right subtree is perfect, so continue left.
// Time: O(log^2 n), Space: O(1).
public class Solution {
    public int countNodes(TreeNode root) {
        int count = 0;
        while (root != null) {
            // Heights of the left and right subtrees (following left edges only).
            int leftHeight = height(root.left), rightHeight = height(root.right);
            if (leftHeight == rightHeight) {
                // Left subtree is perfect: add its nodes plus the root, go right.
                count += 1 << leftHeight;
                root = root.right;
            } else {
                // Right subtree is perfect: add its nodes plus the root, go left.
                count += 1 << rightHeight;
                root = root.left;
            }
        }
        return count;
    }
    private int height(TreeNode node) {
        int height = 0;
        while (node != null) {
            height++;
            node = node.left;
        }
        return height;
    }
}
