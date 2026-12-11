package io.github.xplore.leetcode.p0765;

import java.util.*;
import java.math.*;

public class Solution {
    private int[] parent;

    public int minSwapsCouples(int[] row) {
        int n = row.length >> 1;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int components = n;
        for (int i = 0; i < n; i++) {
            int a = find(row[2 * i] >> 1);
            int b = find(row[2 * i + 1] >> 1);
            if (a != b) {
                parent[a] = b;
                components--;
            }
        }
        return n - components;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
