package io.github.xplore.leetcode.p1373;

import java.util.*;
import java.math.*;

public class Solution {
    private int best = 0;
    private int lo, hi, sm;

    public int maxSumBST(TreeNode root) {
        best = 0;
        dfs(root);
        return best;
    }

    private boolean dfs(TreeNode n) {
        int lmin = Integer.MAX_VALUE, lmax = Integer.MIN_VALUE, ls = 0;
        int rmin = Integer.MAX_VALUE, rmax = Integer.MIN_VALUE, rs = 0;
        boolean ok = true;
        if (n.left != null) {
            ok = dfs(n.left);
            lmin = lo; lmax = hi; ls = sm;
        }
        if (n.right != null) {
            boolean r = dfs(n.right);
            ok = ok && r;
            rmin = lo; rmax = hi; rs = sm;
        }
        if (!ok || n.val <= lmax || n.val >= rmin) return false;
        lo = Math.min(lmin, n.val);
        hi = Math.max(rmax, n.val);
        sm = ls + rs + n.val;
        if (sm > best) best = sm;
        return true;
    }
}
