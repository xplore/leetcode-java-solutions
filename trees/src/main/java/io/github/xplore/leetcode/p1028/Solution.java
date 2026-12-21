package io.github.xplore.leetcode.p1028;

import java.util.*;
import java.math.*;

// Approach: parse the traversal with a stack-like array indexed by depth: a node's parent is the last node at depth - 1.
// Time: O(n), Space: O(h).
public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        int traversalLength = traversal.length();
        TreeNode[] stack = new TreeNode[1001];
        int size = 0;
        int index = 0;
        while (index < traversalLength) {
            // Depth = number of leading dashes.
            int depth = 0;
            while (index < traversalLength && traversal.charAt(index) == '-') {
                depth++;
                index++;
            }
            // Then the node's value.
            int val = 0;
            while (index < traversalLength && traversal.charAt(index) != '-') {
                val = val * 10 + (traversal.charAt(index) - '0');
                index++;
            }
            TreeNode node = new TreeNode(val);
            // The parent is the last node at depth - 1: fill its left child first, then right.
            size = depth;
            if (size > 0) {
                TreeNode parent = stack[size - 1];
                if (parent.left == null) {
                    parent.left = node;
                } else {
                    parent.right = node;
                }
            }
            stack[size++] = node;
        }
        return stack[0];
    }
}
