package io.github.xplore.leetcode.p0129;

import java.util.*;
import java.math.*;

public class Solution {
    public int sumNumbers(TreeNode root) {
        return sum(root, 0);
    }
    private int sum(TreeNode node, int prefix) {
        if (node == null) return 0;
        int value = prefix * 10 + node.val;
        if (node.left == null && node.right == null) return value;
        return sum(node.left, value) + sum(node.right, value);
    }
}
