package io.github.xplore.leetcode.p0113;

import java.util.*;
import java.math.*;

// Approach: DFS with a running path; subtract each value from the target.
// At a leaf with remaining sum 0, copy the path into the result.
// Time: O(n^2) worst case, Space: O(h).
import java.util.*;
public class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        search(root, targetSum, new ArrayList<>(), result);
        return result;
    }
    private void search(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> result) {
        if (node == null) return;
        path.add(node.val);
        // Leaf with the exact remaining sum: record a copy of the path.
        remaining -= node.val;
        if (node.left == null && node.right == null && remaining == 0) result.add(new ArrayList<>(path));
        search(node.left, remaining, path, result);
        search(node.right, remaining, path, result);
        // Backtrack.
        path.remove(path.size() - 1);
    }
}
