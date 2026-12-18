package io.github.xplore.leetcode.p1192;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int m = connections.size();
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * m];
        int[] to = new int[2 * m];
        int e = 0;
        for (int i = 0; i < m; i++) {
            List<Integer> c = connections.get(i);
            int u = c.get(0), v = c.get(1);
            to[e] = v; nxt[e] = head[u]; head[u] = e++;
            to[e] = u; nxt[e] = head[v]; head[v] = e++;
        }
        int[] disc = new int[n];
        int[] low = new int[n];
        int[] parentEdge = new int[n];
        int[] it = new int[n];
        int[] stack = new int[n];
        int timer = 0;
        List<List<Integer>> res = new ArrayList<>();
        for (int s = 0; s < n; s++) {
            if (disc[s] != 0) continue;
            int sp = 0;
            stack[sp++] = s;
            disc[s] = low[s] = ++timer;
            parentEdge[s] = -1;
            it[s] = head[s];
            while (sp > 0) {
                int u = stack[sp - 1];
                int ed = it[u];
                if (ed != -1) {
                    it[u] = nxt[ed];
                    if ((ed ^ 1) == parentEdge[u]) continue;
                    int v = to[ed];
                    if (disc[v] == 0) {
                        disc[v] = low[v] = ++timer;
                        parentEdge[v] = ed;
                        it[v] = head[v];
                        stack[sp++] = v;
                    } else if (disc[v] < low[u]) {
                        low[u] = disc[v];
                    }
                } else {
                    sp--;
                    if (sp > 0) {
                        int p = stack[sp - 1];
                        if (low[u] < low[p]) low[p] = low[u];
                        if (low[u] > disc[p]) {
                            res.add(Arrays.asList(p, u));
                        }
                    }
                }
            }
        }
        return res;
    }
}
