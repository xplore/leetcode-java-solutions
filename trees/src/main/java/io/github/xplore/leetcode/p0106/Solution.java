package io.github.xplore.leetcode.p0106;

import java.util.*;
import java.math.*;

// Approach: iterative construction with a stack, processing the postorder array from the end (root, right, left).
// Mirror of the preorder/inorder solution.
// Time: O(n), Space: O(n).
import java.util.ArrayDeque;
public class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int postorderLength = postorder.length;
        TreeNode root = new TreeNode(postorder[postorderLength - 1]);
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        // 'index' walks the inorder array from the end.
        int index = postorderLength - 1;
        for (int otherIndex = postorderLength - 2; otherIndex >= 0; otherIndex--) {
            TreeNode parent = stack.peek();
            TreeNode node = new TreeNode(postorder[otherIndex]);
            // Top not finished on the right: new node is its right child.
            if (parent.val != inorder[index]) {
                parent.right = node;
            // Right side done: pop finished ancestors; the new node is the left child of the last popped.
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
