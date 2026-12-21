package io.github.xplore.leetcode.p0105;

import java.util.*;
import java.math.*;

// Approach: iterative construction with a stack.
// Each preorder value is the left child of the stack top unless the top equals the current inorder value;
// then we pop until a value that is not the inorder one and attach the node as a right child.
// Time: O(n), Space: O(n).
import java.util.ArrayDeque;
public class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        TreeNode root = new TreeNode(preorder[0]);
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        // 'index' walks the inorder array.
        int index = 0;
        for (int preorderIndex = 1; preorderIndex < preorder.length; preorderIndex++) {
            TreeNode parent = stack.peek();
            TreeNode node = new TreeNode(preorder[preorderIndex]);
            // Top of stack not finished on the left: new node is its left child.
            if (parent.val != inorder[index]) {
                parent.left = node;
            // Left side done: pop finished ancestors; the new node is the right child of the last popped.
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
