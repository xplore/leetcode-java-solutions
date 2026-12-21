package io.github.xplore.leetcode.p0864;

import java.util.*;
import java.math.*;

// Approach: BFS over states (cell, collected keys bitmask). A door is passable only if its key is in the mask.
// Time: O(m * n * 2^k), Space: O(m * n * 2^k).
public class Solution {
    public int shortestPathAllKeys(String[] grid) {
        int gridLength = grid.length, columnCount = grid[0].length();
        int startRow = 0, startColumn = 0, keys = 0;
        for (int gridIndex = 0; gridIndex < gridLength; gridIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                char character = grid[gridIndex].charAt(columnIndex);
                if (character == '@') { startRow = gridIndex; startColumn = columnIndex; }
                else if (character >= 'a' && character <= 'f') keys = Math.max(keys, character - 'a' + 1);
            }
        }
        // 'full' = mask with all keys collected.
        int full = (1 << keys) - 1;
        int states = 1 << keys;
        boolean[] seen = new boolean[gridLength * columnCount * states];
        int[] queue = new int[gridLength * columnCount * states];
        int head = 0, tail = 0;
        queue[tail++] = (startRow * columnCount + startColumn) * states;
        seen[(startRow * columnCount + startColumn) * states] = true;
        int[] rowOffsets = {1, -1, 0, 0}, columnOffsets = {0, 0, 1, -1};
        int steps = 0;
        while (head < tail) {
            for (int size = tail - head; size > 0; size--) {
                int cur = queue[head++];
                int mask = cur % states, pos = cur / states;
                int row = pos / columnCount, column = pos % columnCount;
                if (mask == full) return steps;
                for (int direction = 0; direction < 4; direction++) {
                    int nextRow = row + rowOffsets[direction], nextColumn = column + columnOffsets[direction];
                    if (nextRow < 0 || nextColumn < 0 || nextRow >= gridLength || nextColumn >= columnCount) continue;
                    char character = grid[nextRow].charAt(nextColumn);
                    if (character == '#') continue;
                    int nextMask = mask;
                    // A door needs its key.
                    if (character >= 'A' && character <= 'F') {
                        if ((mask >> (character - 'A') & 1) == 0) continue;
                    // Picking up a key sets its bit.
                    } else if (character >= 'a' && character <= 'f') {
                        nextMask |= 1 << (character - 'a');
                    }
                    int nextState = (nextRow * columnCount + nextColumn) * states + nextMask;
                    if (!seen[nextState]) {
                        seen[nextState] = true;
                        queue[tail++] = nextState;
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}
