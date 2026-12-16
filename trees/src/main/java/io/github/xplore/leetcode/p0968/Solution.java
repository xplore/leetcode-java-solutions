package io.github.xplore.leetcode.p0968;

import java.util.*;
import java.math.*;

public class Solution {
    private int cameras;

    // 0: not covered, 1: covered without camera, 2: has camera
    private int dfs(TreeNode node) {
        if (node == null) return 1;
        int l = dfs(node.left);
        int r = dfs(node.right);
        if (l == 0 || r == 0) {
            cameras++;
            return 2;
        }
        return (l == 2 || r == 2) ? 1 : 0;
    }

    public int minCameraCover(TreeNode root) {
        cameras = 0;
        if (dfs(root) == 0) cameras++;
        return cameras;
    }
}
