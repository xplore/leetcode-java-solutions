package io.github.xplore.leetcode.p0952;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    public int largestComponentSize(int[] nums) {
        int max = 0;
        for (int v : nums) if (v > max) max = v;
        parent = new int[max + 1];
        for (int i = 0; i <= max; i++) parent[i] = i;
        for (int v : nums) {
            int x = v;
            for (int p = 2; (long) p * p <= x; p++) {
                if (x % p == 0) {
                    int a = find(v), b = find(p);
                    if (a != b) parent[a] = b;
                    while (x % p == 0) x /= p;
                }
            }
            if (x > 1) {
                int a = find(v), b = find(x);
                if (a != b) parent[a] = b;
            }
        }
        int[] count = new int[max + 1];
        int best = 0;
        for (int v : nums) {
            int r = find(v);
            if (++count[r] > best) best = count[r];
        }
        return best;
    }
}
