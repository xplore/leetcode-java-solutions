package io.github.xplore.leetcode.p0839;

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

    public int numSimilarGroups(String[] strs) {
        int n = strs.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int groups = n;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int a = find(i), b = find(j);
                if (a == b) continue;
                if (similar(strs[i], strs[j])) {
                    parent[a] = b;
                    groups--;
                }
            }
        }
        return groups;
    }

    private boolean similar(String s, String t) {
        int diff = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != t.charAt(i) && ++diff > 2) return false;
        }
        return true;
    }
}
