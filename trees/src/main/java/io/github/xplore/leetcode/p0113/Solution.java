package io.github.xplore.leetcode.p0113;

import java.util.*;
import java.math.*;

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
        remaining -= node.val;
        if (node.left == null && node.right == null && remaining == 0) result.add(new ArrayList<>(path));
        search(node.left, remaining, path, result);
        search(node.right, remaining, path, result);
        path.remove(path.size() - 1);
    }
}
