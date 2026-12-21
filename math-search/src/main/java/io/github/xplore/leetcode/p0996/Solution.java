package io.github.xplore.leetcode.p0996;

import java.util.*;
import java.math.*;

// Approach: backtracking over permutations of the sorted array, skipping duplicates; precompute which pairs sum to a perfect square.
// Time: O(n!) worst case, Space: O(n^2).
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
        // ok[i][j] = a[i] + a[j] is a perfect square.
        for (int index = 0; index < n; index++) {
            for (int innerIndex = 0; innerIndex < n; innerIndex++) {
                int sum = a[index] + a[innerIndex];
                int right = (int) Math.sqrt(sum);
                while (right * right < sum) right++;
                while (right * right > sum) right--;
                ok[index][innerIndex] = right * right == sum;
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
        for (int index = 0; index < n; index++) {
            if (used[index]) continue;
            // Skip duplicate values at the same depth.
            if (index > 0 && a[index] == a[index - 1] && !used[index - 1]) continue;
            // The sum with the previous element must be a perfect square.
            if (last >= 0 && !ok[last][index]) continue;
            used[index] = true;
            dfs(depth + 1, index);
            used[index] = false;
        }
    }
}
