package io.github.xplore.leetcode.p0773;

import java.util.*;
import java.math.*;

public class Solution {
    private static final int[][] NEIGHBORS = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};

    public int slidingPuzzle(int[][] board) {
        int start = 0;
        for (int i = 0; i < 6; i++) {
            start |= board[i / 3][i % 3] << (3 * i);
        }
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
                while (((state >> (3 * zero)) & 7) != 0) {
                    zero++;
                }
                for (int nb : NEIGHBORS[zero]) {
                    int v = (state >> (3 * nb)) & 7;
                    int next = (state & ~(7 << (3 * nb))) | (v << (3 * zero));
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
