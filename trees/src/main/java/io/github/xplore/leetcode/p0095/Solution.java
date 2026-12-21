package io.github.xplore.leetcode.p0095;

import java.util.*;
import java.math.*;

// Approach: recursion over the root value.
// For each root in [start, end], combine every left subtree from smaller values with every right subtree from larger values.
// Time: O(Catalan(n) * n), Space: O(Catalan(n) * n).
import java.util.*;
public class Solution {
    public List<TreeNode> generateTrees(int count) {
        return build(1, count);
    }
    private List<TreeNode> build(int start, int end) {
        List<TreeNode> result = new ArrayList<>();
        // Empty range: a single null subtree.
        if (start > end) {
            result.add(null);
            return result;
        }
        for (int value = start; value <= end; value++) {
            // Build all left and right subtrees, then pair them up.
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
