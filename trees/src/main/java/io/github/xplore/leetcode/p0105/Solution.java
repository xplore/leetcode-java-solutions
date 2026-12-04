package io.github.xplore.leetcode.p0105;

import java.util.*;
import java.math.*;

import java.util.ArrayDeque;
public class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        TreeNode root = new TreeNode(preorder[0]);
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        int index = 0;
        for (int i = 1; i < preorder.length; i++) {
            TreeNode parent = stack.peek();
            TreeNode node = new TreeNode(preorder[i]);
            if (parent.val != inorder[index]) {
                parent.left = node;
            } else {
                while (!stack.isEmpty() && stack.peek().val == inorder[index]) {
                    parent = stack.pop();
                    index++;
                }
                parent.right = node;
            }
            stack.push(node);
        }
        return root;
    }
}
