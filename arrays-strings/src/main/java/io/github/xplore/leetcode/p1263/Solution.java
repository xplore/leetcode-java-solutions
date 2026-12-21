package io.github.xplore.leetcode.p1263;

import java.util.*;
import java.math.*;

// Approach: 0-1 BFS (Dijkstra with a deque) over states (box position, player position). Player moves cost 0 (push to front); box pushes cost 1 (push to back).
// Time: O((rows*cols)^2), Space: O((rows*cols)^2).
import java.util.*;

public class Solution {
    public int minPushBox(char[][] grid) {
        int rowCount = grid.length;
        int columnCount = grid[0].length;
        int playerStart = 0;
        int boxStart = 0;
        int targetPosition = 0;
        // Locate the player, box and target.
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                char character = grid[rowIndex][columnIndex];
                if (character == 'S') {
                    playerStart = rowIndex * columnCount + columnIndex;
                } else if (character == 'B') {
                    boxStart = rowIndex * columnCount + columnIndex;
                } else if (character == 'T') {
                    targetPosition = rowIndex * columnCount + columnIndex;
                }
            }
        }
        int cells = rowCount * columnCount;
        // dist[box * cells + player] = fewest pushes so far.
        int[] dist = new int[cells * cells];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int cap = dist.length * 2 + 4;
        int[] deque = new int[cap];
        int head = cap / 2;
        int tail = head;
        int start = boxStart * cells + playerStart;
        dist[start] = 0;
        deque[tail++] = start;
        int[] rowOffsets = {1, -1, 0, 0};
        int[] columnOffsets = {0, 0, 1, -1};
        boolean[] done = new boolean[dist.length];
        // Process states in order of pushes.
        while (head < tail) {
            int cur = deque[head++];
            if (done[cur]) {
                continue;
            }
            done[cur] = true;
            int second = cur / cells;
            int position = cur % cells;
            int distance = dist[cur];
            // Box on target: answer.
            if (second == targetPosition) {
                return distance;
            }
            int playerRow = position / columnCount;
            int playerColumn = position % columnCount;
            for (int thirdIndex = 0; thirdIndex < 4; thirdIndex++) {
                int nextRow = playerRow + rowOffsets[thirdIndex];
                int nextColumn = playerColumn + columnOffsets[thirdIndex];
                if (nextRow < 0 || nextColumn < 0 || nextRow >= rowCount || nextColumn >= columnCount || grid[nextRow][nextColumn] == '#') {
                    continue;
                }
                int newPlayerPosition = nextRow * columnCount + nextColumn;
                // Player steps onto the box: this pushes it one cell further.
                if (newPlayerPosition == second) {
                    int boxRow = nextRow + rowOffsets[thirdIndex];
                    int boxColumn = nextColumn + columnOffsets[thirdIndex];
                    if (boxRow < 0 || boxColumn < 0 || boxRow >= rowCount || boxColumn >= columnCount || grid[boxRow][boxColumn] == '#') {
                        continue;
                    }
                    int nextState = (boxRow * columnCount + boxColumn) * cells + newPlayerPosition;
                    if (dist[nextState] > distance + 1) {
                        dist[nextState] = distance + 1;
                        deque[tail++] = nextState;
                    }
                // Plain player move: no push, cost 0 so goes to the front of the deque.
                } else {
                    int nextState = second * cells + newPlayerPosition;
                    if (dist[nextState] > distance) {
                        dist[nextState] = distance;
                        deque[--head] = nextState;
                    }
                }
            }
        }
        return -1;
    }
}
