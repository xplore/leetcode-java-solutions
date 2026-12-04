package io.github.xplore.leetcode.p0337;

import java.util.*;
import java.math.*;

public class Solution {
    public int rob(TreeNode root) {
        int[] result = best(root);
        return Math.max(result[0], result[1]);
    }
    private int[] best(TreeNode node) {
        if (node == null) return new int[2];
        int[] left = best(node.left), right = best(node.right);
        int skip = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        int take = node.val + left[0] + right[0];
        return new int[]{skip, take};
    }
}
