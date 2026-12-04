package io.github.xplore.leetcode.p0106;

import java.util.*;
import java.math.*;

import java.util.ArrayDeque;
public class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = postorder.length;
        TreeNode root = new TreeNode(postorder[n - 1]);
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        int index = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            TreeNode parent = stack.peek();
            TreeNode node = new TreeNode(postorder[i]);
            if (parent.val != inorder[index]) {
                parent.right = node;
            } else {
                while (!stack.isEmpty() && stack.peek().val == inorder[index]) {
                    parent = stack.pop();
                    index--;
                }
                parent.left = node;
            }
            stack.push(node);
        }
        return root;
    }
}
