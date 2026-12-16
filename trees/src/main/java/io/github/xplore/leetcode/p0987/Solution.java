package io.github.xplore.leetcode.p0987;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private int[][] nodes = new int[1024][];
    private int cnt;

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        cnt = 0;
        dfs(root, 0, 0);
        Arrays.sort(nodes, 0, cnt, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2]));
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < cnt; i++) {
            if (i == 0 || nodes[i][0] != nodes[i - 1][0]) {
                res.add(new ArrayList<>());
            }
            res.get(res.size() - 1).add(nodes[i][2]);
        }
        return res;
    }

    private void dfs(TreeNode node, int col, int row) {
        if (node == null) {
            return;
        }
        if (cnt == nodes.length) {
            nodes = Arrays.copyOf(nodes, cnt * 2);
        }
        nodes[cnt++] = new int[] {col, row, node.val};
        dfs(node.left, col - 1, row + 1);
        dfs(node.right, col + 1, row + 1);
    }
}
