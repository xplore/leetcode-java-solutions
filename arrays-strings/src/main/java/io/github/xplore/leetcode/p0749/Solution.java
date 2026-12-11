package io.github.xplore.leetcode.p0749;

import java.util.*;
import java.math.*;

public class Solution {
    public int containVirus(int[][] isInfected) {
        int m = isInfected.length, n = isInfected[0].length, cells = m * n;
        int[] seen = new int[cells], frontierMark = new int[cells], stack = new int[cells];
        int[] dr = {1, -1, 0, 0}, dc = {0, 0, 1, -1};
        int round = 0, regionId = 0, total = 0;
        while (true) {
            round++;
            java.util.ArrayList<int[]> regions = new java.util.ArrayList<>(), frontiers = new java.util.ArrayList<>();
            java.util.ArrayList<Integer> walls = new java.util.ArrayList<>();
            int[] frontierBuffer = new int[cells];
            int best = -1;
            for (int start = 0; start < cells; start++) {
                if (isInfected[start / n][start % n] != 1 || seen[start] == round) continue;
                regionId++;
                int top = 0, size = 0, frontierSize = 0, wallCount = 0;
                int[] region = new int[cells];
                stack[top++] = start;
                seen[start] = round;
                while (top > 0) {
                    int cell = stack[--top], r = cell / n, c = cell % n;
                    region[size++] = cell;
                    for (int d = 0; d < 4; d++) {
                        int nr = r + dr[d], nc = c + dc[d];
                        if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;
                        int next = nr * n + nc, value = isInfected[nr][nc];
                        if (value == 0) {
                            wallCount++;
                            if (frontierMark[next] != regionId) { frontierMark[next] = regionId; frontierBuffer[frontierSize++] = next; }
                        } else if (value == 1 && seen[next] != round) {
                            seen[next] = round;
                            stack[top++] = next;
                        }
                    }
                }
                regions.add(java.util.Arrays.copyOf(region, size));
                frontiers.add(java.util.Arrays.copyOf(frontierBuffer, frontierSize));
                walls.add(wallCount);
                if (best < 0 || frontierSize > frontiers.get(best).length) best = regions.size() - 1;
            }
            if (best < 0 || frontiers.get(best).length == 0) return total;
            total += walls.get(best);
            for (int cell : regions.get(best)) isInfected[cell / n][cell % n] = -1;
            for (int i = 0; i < frontiers.size(); i++) {
                if (i == best) continue;
                for (int cell : frontiers.get(i)) isInfected[cell / n][cell % n] = 1;
            }
        }
    }
}
