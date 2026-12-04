package io.github.xplore.leetcode.p0222;

import java.util.*;
import java.math.*;

public class Solution {
    public int countNodes(TreeNode root) {
        int count = 0;
        while (root != null) {
            int leftHeight = height(root.left), rightHeight = height(root.right);
            if (leftHeight == rightHeight) {
                count += 1 << leftHeight;
                root = root.right;
            } else {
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
