package io.github.xplore.leetcode.p1373;

import java.util.*;
import java.math.*;

// Approach: post-order DFS returning whether a subtree is a BST, passing up its min, max and sum through fields (lo, hi, sm). Track the best sum over valid BSTs.
// Time: O(n), Space: O(h).
public class Solution {
    private int best = 0;
    private int lo, hi, sm;

    public int maxSumBST(TreeNode root) {
        best = 0;
        dfs(root);
        return best;
    }

    private boolean dfs(TreeNode node) {
        // Defaults when a child is missing.
        int lmin = Integer.MAX_VALUE, lmax = Integer.MIN_VALUE, leftSum = 0;
        int rmin = Integer.MAX_VALUE, rmax = Integer.MIN_VALUE, rightSum = 0;
        boolean isValid = true;
        // Left subtree results.
        if (node.left != null) {
            isValid = dfs(node.left);
            lmin = lo; lmax = hi; leftSum = sm;
        }
        // Right subtree results.
        if (node.right != null) {
            boolean flag = dfs(node.right);
            isValid = isValid && flag;
            rmin = lo; rmax = hi; rightSum = sm;
        }
        // Invalid if a subtree is invalid or the BST ordering breaks at this node.
        if (!isValid || node.val <= lmax || node.val >= rmin) return false;
        // Report this subtree's min, max and sum to the parent.
        lo = Math.min(lmin, node.val);
        hi = Math.max(rmax, node.val);
        sm = leftSum + rightSum + node.val;
        // Update the best BST sum.
        if (sm > best) best = sm;
        return true;
    }
}
