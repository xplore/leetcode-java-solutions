package io.github.xplore.leetcode.p0749;

import java.util.*;
import java.math.*;

// Approach: simulate day by day. Find connected infected regions (DFS), count their threatened frontier cells and walls needed; wall off the region threatening the most cells,
// then let the other regions spread to their frontier.
// Time: O((m*n)^2) worst case, Space: O(m*n).
public class Solution {
    public int containVirus(int[][] isInfected) {
        int rowCount = isInfected.length, columnCount = isInfected[0].length, cells = rowCount * columnCount;
        int[] seen = new int[cells], frontierMark = new int[cells], stack = new int[cells];
        int[] rowOffsets = {1, -1, 0, 0}, columnOffsets = {0, 0, 1, -1};
        int round = 0, regionId = 0, total = 0;
        while (true) {
            round++;
            java.util.ArrayList<int[]> regions = new java.util.ArrayList<>(), frontiers = new java.util.ArrayList<>();
            java.util.ArrayList<Integer> walls = new java.util.ArrayList<>();
            int[] frontierBuffer = new int[cells];
            int best = -1;
            // Find every infected region and its frontier of uninfected neighbours.
            for (int start = 0; start < cells; start++) {
                if (isInfected[start / columnCount][start % columnCount] != 1 || seen[start] == round) continue;
                regionId++;
                int top = 0, size = 0, frontierSize = 0, wallCount = 0;
                int[] region = new int[cells];
                stack[top++] = start;
                seen[start] = round;
                while (top > 0) {
                    int cell = stack[--top], row = cell / columnCount, column = cell % columnCount;
                    region[size++] = cell;
                    for (int direction = 0; direction < 4; direction++) {
                        int nextRow = row + rowOffsets[direction], nextColumn = column + columnOffsets[direction];
                        if (nextRow < 0 || nextRow >= rowCount || nextColumn < 0 || nextColumn >= columnCount) continue;
                        int next = nextRow * columnCount + nextColumn, value = isInfected[nextRow][nextColumn];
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
                // Remember the region with the largest frontier.
                if (best < 0 || frontierSize > frontiers.get(best).length) best = regions.size() - 1;
            }
            // No more threats: done.
            if (best < 0 || frontiers.get(best).length == 0) return total;
            total += walls.get(best);
            // Quarantine the worst region (mark as -1).
            for (int cell : regions.get(best)) isInfected[cell / columnCount][cell % columnCount] = -1;
            for (int frontierIndex = 0; frontierIndex < frontiers.size(); frontierIndex++) {
                if (frontierIndex == best) continue;
                // The remaining regions spread.
                for (int cell : frontiers.get(frontierIndex)) isInfected[cell / columnCount][cell % columnCount] = 1;
            }
        }
    }
}
