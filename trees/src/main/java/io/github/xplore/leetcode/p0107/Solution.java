package io.github.xplore.leetcode.p0107;

import java.util.*;
import java.math.*;

// Approach: BFS by levels, then reverse the list of levels.
// Time: O(n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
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
        // Bottom level first.
        Collections.reverse(result);
        return result;
    }
}
