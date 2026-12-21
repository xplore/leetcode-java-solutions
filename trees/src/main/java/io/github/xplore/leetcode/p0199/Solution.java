package io.github.xplore.leetcode.p0199;

import java.util.*;
import java.math.*;

// Approach: DFS visiting the right child first; the first node reached at each depth is the rightmost.
// Time: O(n), Space: O(h).
import java.util.*;
public class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        visit(root, 0, result);
        return result;
    }
    private void visit(TreeNode node, int depth, List<Integer> result) {
        if (node == null) return;
        // First time reaching this depth: this node is visible from the right.
        if (depth == result.size()) result.add(node.val);
        visit(node.right, depth + 1, result);
        visit(node.left, depth + 1, result);
    }
}
