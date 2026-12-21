package io.github.xplore.leetcode.p0230;

import java.util.*;
import java.math.*;

// Approach: iterative in-order traversal with a stack; the k-th visited node is the answer.
// Time: O(h + k), Space: O(h).
import java.util.ArrayDeque;
public class Solution {
    public int kthSmallest(TreeNode root, int remaining) {
        ArrayDeque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root;
        while (current != null || !stack.isEmpty()) {
            // Go as far left as possible.
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            // Count down visited nodes; stop at the k-th.
            if (--remaining == 0) return current.val;
            current = current.right;
        }
        throw new IllegalArgumentException();
    }
}
