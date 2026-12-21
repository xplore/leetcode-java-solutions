package io.github.xplore.leetcode.p0407;

import java.util.*;
import java.math.*;

// Approach: Dijkstra-like flood from the boundary using a min-heap of cell heights.
// Popping the lowest wall, each unvisited neighbour holds water up to that wall's height.
// Time: O(m*n log(m*n)), Space: O(m*n).
import java.util.*;
public class Solution {
    public int trapRainWater(int[][] heightMap) {
        int rows = heightMap.length, columns = heightMap[0].length;
        if (rows < 3 || columns < 3) return 0;
        boolean[] visited = new boolean[rows * columns];
        PriorityQueue<int[]> boundary = new PriorityQueue<>(Comparator.comparingInt(cell -> cell[0]));
        // Start with all boundary cells.
        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columns; columnIndex++) {
                if (rowIndex == 0 || rowIndex == rows - 1 || columnIndex == 0 || columnIndex == columns - 1) {
                    int index = rowIndex * columns + columnIndex;
                    boundary.add(new int[]{heightMap[rowIndex][columnIndex], index});
                    visited[index] = true;
                }
            }
        }
        int water = 0;
        int[] directions = {-1, 0, 1, 0, -1};
        // Always expand from the lowest wall.
        while (!boundary.isEmpty()) {
            int[] cell = boundary.remove();
            int row = cell[1] / columns, column = cell[1] % columns;
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + directions[direction], nextColumn = column + directions[direction + 1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns || visited[nextRow * columns + nextColumn]) continue;
                visited[nextRow * columns + nextColumn] = true;
                // Water above this neighbour; its new wall height is the max of both.
                water += Math.max(0, cell[0] - heightMap[nextRow][nextColumn]);
                boundary.add(new int[]{Math.max(cell[0], heightMap[nextRow][nextColumn]), nextRow * columns + nextColumn});
            }
        }
        return water;
    }
}
