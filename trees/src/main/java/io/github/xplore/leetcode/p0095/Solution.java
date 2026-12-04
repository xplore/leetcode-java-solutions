package io.github.xplore.leetcode.p0095;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<TreeNode> generateTrees(int n) {
        return build(1, n);
    }
    private List<TreeNode> build(int start, int end) {
        List<TreeNode> result = new ArrayList<>();
        if (start > end) {
            result.add(null);
            return result;
        }
        for (int value = start; value <= end; value++) {
            List<TreeNode> leftTrees = build(start, value - 1);
            List<TreeNode> rightTrees = build(value + 1, end);
            for (TreeNode left : leftTrees) {
                for (TreeNode right : rightTrees) {
                    result.add(new TreeNode(value, left, right));
                }
            }
        }
        return result;
    }
}
