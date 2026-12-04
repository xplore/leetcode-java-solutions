package io.github.xplore.leetcode.p0173;

import java.util.*;
import java.math.*;

import java.util.ArrayDeque;
public class BSTIterator {
    private final ArrayDeque<TreeNode> stack = new ArrayDeque<>();
    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }
    public int next() {
        TreeNode node = stack.pop();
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
