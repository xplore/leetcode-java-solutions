package io.github.xplore.leetcode.p0173;

import java.util.*;
import java.math.*;

// Approach: controlled in-order traversal with a stack holding the path of left descendants.
// Time: O(1) amortised per call, Space: O(h).
import java.util.ArrayDeque;
public class BSTIterator {
    private final ArrayDeque<TreeNode> stack = new ArrayDeque<>();
    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }
    public int next() {
        // The next smallest is on top of the stack.
        TreeNode node = stack.pop();
        // After visiting a node, descend into its right subtree's left spine.
        pushLeft(node.right);
        return node.val;
    }
    public boolean hasNext() {
        return !stack.isEmpty();
    }
    private void pushLeft(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
}
