package io.github.xplore.leetcode.p1028;

import java.util.*;
import java.math.*;

public class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        int n = traversal.length();
        TreeNode[] stack = new TreeNode[1001];
        int size = 0;
        int i = 0;
        while (i < n) {
            int depth = 0;
            while (i < n && traversal.charAt(i) == '-') {
                depth++;
                i++;
            }
            int val = 0;
            while (i < n && traversal.charAt(i) != '-') {
                val = val * 10 + (traversal.charAt(i) - '0');
                i++;
            }
            TreeNode node = new TreeNode(val);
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
