package io.github.xplore.leetcode.p0987;

import java.util.*;
import java.math.*;

// Approach: DFS collecting (column, row, value) for every node, then sort by column, row, value and group by column.
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    private int[][] nodes = new int[1024][];
    private int cnt;

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        cnt = 0;
        dfs(root, 0, 0);
        // Sort by column, then row, then value.
        Arrays.sort(nodes, 0, cnt, (first, second) -> first[0] != second[0] ? Integer.compare(first[0], second[0]) : first[1] != second[1] ? Integer.compare(first[1], second[1]) : Integer.compare(first[2], second[2]));
        List<List<Integer>> res = new ArrayList<>();
        for (int index = 0; index < cnt; index++) {
            // New column starts a new list.
            if (index == 0 || nodes[index][0] != nodes[index - 1][0]) {
                res.add(new ArrayList<>());
            }
            res.get(res.size() - 1).add(nodes[index][2]);
        }
        return res;
    }

    private void dfs(TreeNode node, int col, int row) {
        if (node == null) {
            return;
        }
        // Grow the node array when full.
        if (cnt == nodes.length) {
            nodes = Arrays.copyOf(nodes, cnt * 2);
        }
        nodes[cnt++] = new int[] {col, row, node.val};
        dfs(node.left, col - 1, row + 1);
        dfs(node.right, col + 1, row + 1);
    }
}
