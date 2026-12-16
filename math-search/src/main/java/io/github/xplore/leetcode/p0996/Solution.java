package io.github.xplore.leetcode.p0996;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private int n, res;
    private int[] a;
    private boolean[] used;
    private boolean[][] ok;

    public int numSquarefulPerms(int[] nums) {
        n = nums.length;
        a = nums.clone();
        Arrays.sort(a);
        used = new boolean[n];
        ok = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int s = a[i] + a[j];
                int r = (int) Math.sqrt(s);
                while (r * r < s) r++;
                while (r * r > s) r--;
                ok[i][j] = r * r == s;
            }
        }
        res = 0;
        dfs(0, -1);
        return res;
    }

    private void dfs(int depth, int last) {
        if (depth == n) {
            res++;
            return;
        }
        for (int i = 0; i < n; i++) {
            if (used[i]) continue;
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
            if (last >= 0 && !ok[last][i]) continue;
            used[i] = true;
            dfs(depth + 1, i);
            used[i] = false;
        }
    }
}
