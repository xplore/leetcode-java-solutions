package io.github.xplore.leetcode.p0103;

import java.util.*;
import java.math.*;

// Approach: BFS by levels; fill each level's array from the left or from the right alternately.
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        // Direction flag flips every level.
        boolean forward = true;
        while (!queue.isEmpty()) {
            int size = queue.size();
            Integer[] level = new Integer[size];
            for (int index = 0; index < size; index++) {
                TreeNode node = queue.remove();
                // Write into the mirrored position when going right-to-left.
                level[forward ? index : size - 1 - index] = node.val;
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.add(Arrays.asList(level));
            forward = !forward;
        }
        return result;
    }
}
