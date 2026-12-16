package io.github.xplore.leetcode.p1036;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    private static final int LIM = 1_000_000;

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        int b = blocked.length;
        if (b < 2) return true;
        Set<Long> block = new HashSet<>();
        for (int[] p : blocked) {
            block.add((long) p[0] * LIM + p[1]);
        }
        int limit = b * (b - 1) / 2;
        return bfs(block, source, target, limit) && bfs(block, target, source, limit);
    }

    private boolean bfs(Set<Long> block, int[] s, int[] t, int limit) {
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        Set<Long> seen = new HashSet<>();
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(s);
        seen.add((long) s[0] * LIM + s[1]);
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int d = 0; d < 4; d++) {
                int x = cur[0] + dx[d], y = cur[1] + dy[d];
                if (x < 0 || y < 0 || x >= LIM || y >= LIM) continue;
                long key = (long) x * LIM + y;
                if (block.contains(key) || !seen.add(key)) continue;
                if (x == t[0] && y == t[1]) return true;
                q.add(new int[] {x, y});
            }
            if (seen.size() > limit) return true;
        }
        return false;
    }
}
