package io.github.xplore.leetcode.p0882;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int reachableNodes(int[][] edges, int maxMoves, int n) {
        int m = edges.length;
        int[] head = new int[n];
        Arrays.fill(head, -1);
        int[] nxt = new int[2 * m], to = new int[2 * m], cnt = new int[2 * m];
        int e = 0;
        for (int[] ed : edges) {
            to[e] = ed[1]; cnt[e] = ed[2]; nxt[e] = head[ed[0]]; head[ed[0]] = e++;
            to[e] = ed[0]; cnt[e] = ed[2]; nxt[e] = head[ed[1]]; head[ed[1]] = e++;
        }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0, 0});
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d > dist[u]) continue;
            for (int i = head[u]; i != -1; i = nxt[i]) {
                long nd = (long) d + cnt[i] + 1;
                if (nd <= maxMoves && nd < dist[to[i]]) {
                    dist[to[i]] = (int) nd;
                    pq.add(new int[]{(int) nd, to[i]});
                }
            }
        }
        int res = 0;
        for (int i = 0; i < n; i++) if (dist[i] <= maxMoves) res++;
        for (int[] ed : edges) {
            int a = dist[ed[0]] <= maxMoves ? maxMoves - dist[ed[0]] : 0;
            int b = dist[ed[1]] <= maxMoves ? maxMoves - dist[ed[1]] : 0;
            res += Math.min(ed[2], a + b);
        }
        return res;
    }
}
