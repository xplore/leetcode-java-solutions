package io.github.xplore.leetcode.p0834;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        int[] head = new int[n];
        java.util.Arrays.fill(head, -1);
        int[] nxt = new int[2 * (n - 1)];
        int[] to = new int[2 * (n - 1)];
        int e = 0;
        for (int[] ed : edges) {
            to[e] = ed[1];
            nxt[e] = head[ed[0]];
            head[ed[0]] = e++;
            to[e] = ed[0];
            nxt[e] = head[ed[1]];
            head[ed[1]] = e++;
        }
        int[] order = new int[n];
        int[] parent = new int[n];
        int[] depth = new int[n];
        parent[0] = -1;
        int qh = 0, qt = 0;
        order[qt++] = 0;
        long sumDepth = 0;
        while (qh < qt) {
            int u = order[qh++];
            sumDepth += depth[u];
            for (int i = head[u]; i != -1; i = nxt[i]) {
                int v = to[i];
                if (v != parent[u]) {
                    parent[v] = u;
                    depth[v] = depth[u] + 1;
                    order[qt++] = v;
                }
            }
        }
        int[] cnt = new int[n];
        java.util.Arrays.fill(cnt, 1);
        for (int i = n - 1; i > 0; i--) {
            int u = order[i];
            cnt[parent[u]] += cnt[u];
        }
        int[] ans = new int[n];
        ans[0] = (int) sumDepth;
        for (int i = 1; i < n; i++) {
            int u = order[i];
            ans[u] = ans[parent[u]] - cnt[u] + (n - cnt[u]);
        }
        return ans;
    }
}
