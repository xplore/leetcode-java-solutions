package io.github.xplore.leetcode.p0102;

import java.util.*;
import java.math.*;

// Approach: BFS with a queue, one level per outer-loop iteration.
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            // Process exactly the nodes currently in the queue (one level).
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int index = 0; index < size; index++) {
                TreeNode node = queue.remove();
                level.add(node.val);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.add(level);
        }
        return result;
    }
}
