package io.github.xplore.leetcode.p0773;

import java.util.*;
import java.math.*;

// Approach: BFS over board states packed into 18 bits (3 bits per cell); swap the 0 with each neighbouring cell.
// Time: O(720), Space: O(2^18).
public class Solution {
    // Neighbouring cell indices of each position in the flattened 2x3 board.
    private static final int[][] NEIGHBORS = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};

    public int slidingPuzzle(int[][] board) {
        int start = 0;
        for (int index = 0; index < 6; index++) {
            start |= board[index / 3][index % 3] << (3 * index);
        }
        // Goal state 1 2 3 4 5 0.
        int target = 1 | (2 << 3) | (3 << 6) | (4 << 9) | (5 << 12);
        if (start == target) {
            return 0;
        }
        boolean[] seen = new boolean[1 << 18];
        int[] queue = new int[720];
        int head = 0, tail = 0;
        queue[tail++] = start;
        seen[start] = true;
        int steps = 0;
        while (head < tail) {
            steps++;
            for (int size = tail - head; size > 0; size--) {
                int state = queue[head++];
                int zero = 0;
                // Find the position of the empty cell (0).
                while (((state >> (3 * zero)) & 7) != 0) {
                    zero++;
                }
                for (int neighbor : NEIGHBORS[zero]) {
                    // Swap the empty cell with a neighbour.
                    int toNode = (state >> (3 * neighbor)) & 7;
                    int next = (state & ~(7 << (3 * neighbor))) | (toNode << (3 * zero));
                    if (next == target) {
                        return steps;
                    }
                    if (!seen[next]) {
                        seen[next] = true;
                        queue[tail++] = next;
                    }
                }
            }
        }
        return -1;
    }
}
