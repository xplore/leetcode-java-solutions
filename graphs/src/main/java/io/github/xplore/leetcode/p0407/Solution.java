package io.github.xplore.leetcode.p0407;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public int trapRainWater(int[][] heightMap) {
        int rows = heightMap.length, columns = heightMap[0].length;
        if (rows < 3 || columns < 3) return 0;
        boolean[] visited = new boolean[rows * columns];
        PriorityQueue<int[]> boundary = new PriorityQueue<>(Comparator.comparingInt(cell -> cell[0]));
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == columns - 1) {
                    int index = r * columns + c;
                    boundary.add(new int[]{heightMap[r][c], index});
                    visited[index] = true;
                }
            }
        }
        int water = 0;
        int[] directions = {-1, 0, 1, 0, -1};
        while (!boundary.isEmpty()) {
            int[] cell = boundary.remove();
            int r = cell[1] / columns, c = cell[1] % columns;
            for (int d = 0; d < 4; d++) {
                int nr = r + directions[d], nc = c + directions[d + 1];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= columns || visited[nr * columns + nc]) continue;
                visited[nr * columns + nc] = true;
                water += Math.max(0, cell[0] - heightMap[nr][nc]);
                boundary.add(new int[]{Math.max(cell[0], heightMap[nr][nc]), nr * columns + nc});
            }
        }
        return water;
    }
}
