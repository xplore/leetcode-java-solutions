package io.github.xplore.leetcode.p0685;

import java.util.*;
import java.math.*;

public class Solution { public int[] findRedundantDirectedConnection(int[][] edges) { int n = edges.length; int[] pe = new int[n + 1]; int b1 = -1, b2 = -1; for (int i = 0; i < n; i++) { int v = edges[i][1]; if (pe[v] > 0) { b1 = pe[v] - 1; b2 = i; } else pe[v] = i + 1; } int[] uf = new int[n + 1]; for (int i = 0; i <= n; i++) uf[i] = i; for (int i = 0; i < n; i++) { if (i == b2) continue; int u = edges[i][0], v = edges[i][1]; while (uf[u] != u) { uf[u] = uf[uf[u]]; u = uf[u]; } while (uf[v] != v) { uf[v] = uf[uf[v]]; v = uf[v]; } if (u == v) return b1 < 0 ? edges[i] : edges[b1]; uf[v] = u; } return edges[b2]; } }
