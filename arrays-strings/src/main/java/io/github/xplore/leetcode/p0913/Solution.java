package io.github.xplore.leetcode.p0913;

import java.util.*;
import java.math.*;

// Approach: retrograde analysis (backward BFS on game states). A state is (mouse, cat, whose turn); terminal states are known
// (mouse at hole 0 = mouse wins, cat on mouse = cat wins). Work backwards: a state is a win for the player to move if some move reaches a state they win,
// and a loss if all moves lead to states the opponent wins (tracked with degree counts).
// Time: O(n^3), Space: O(n^2).
import java.util.*;

public class Solution {
    public int catMouseGame(int[][] graph) {
        int rowCount = graph.length;
        // res[mouse][cat][turn]: 0 = unknown, 1 = mouse wins, 2 = cat wins.
        // state: mouse, cat, turn (0 mouse, 1 cat); result 0 unknown, 1 mouse win, 2 cat win
        int[][][] res = new int[rowCount][rowCount][2];
        // deg = number of moves available in each state (the cat cannot enter hole 0).
        int[][][] deg = new int[rowCount][rowCount][2];
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < rowCount; columnIndex++) {
                deg[rowIndex][columnIndex][0] = graph[rowIndex].length;
                int columnCount = graph[columnIndex].length;
                for (int xCoordinate : graph[columnIndex]) if (xCoordinate == 0) { columnCount--; break; }
                deg[rowIndex][columnIndex][1] = columnCount;
            }
        }
        int[] queue = new int[rowCount * rowCount * 2];
        int queueHead = 0, queueTail = 0;
        // Initial terminal states: mouse in the hole, or cat catches the mouse.
        for (int rowIndex = 1; rowIndex < rowCount; rowIndex++) {
            for (int target = 0; target < 2; target++) {
                res[0][rowIndex][target] = 1;
                queue[queueTail++] = (0 * rowCount + rowIndex) * 2 + target;
                res[rowIndex][rowIndex][target] = 2;
                queue[queueTail++] = (rowIndex * rowCount + rowIndex) * 2 + target;
            }
        }
        // Propagate known results to their predecessor states.
        while (queueHead < queueTail) {
            int sum = queue[queueHead++];
            int target = sum & 1, half = sum >> 1;
            int middle = half / rowCount, column = half % rowCount;
            int row = res[middle][column][target];
            if (target == 0) {
                // Previous move was the cat's: look at the cat's previous positions.
                // previous turn was cat's: cat moved from pc to c
                for (int previousCat : graph[column]) {
                    if (previousCat == 0 || res[middle][previousCat][1] != 0) continue;
                    if (row == 2) {
                        res[middle][previousCat][1] = 2;
                        queue[queueTail++] = (middle * rowCount + previousCat) * 2 + 1;
                    } else if (--deg[middle][previousCat][1] == 0) {
                        res[middle][previousCat][1] = 1;
                        queue[queueTail++] = (middle * rowCount + previousCat) * 2 + 1;
                    }
                }
            // Previous move was the mouse's: look at the mouse's previous positions.
            } else {
                for (int previousMouse : graph[middle]) {
                    if (res[previousMouse][column][0] != 0) continue;
                    if (row == 1) {
                        res[previousMouse][column][0] = 1;
                        queue[queueTail++] = (previousMouse * rowCount + column) * 2;
                    } else if (--deg[previousMouse][column][0] == 0) {
                        res[previousMouse][column][0] = 2;
                        queue[queueTail++] = (previousMouse * rowCount + column) * 2;
                    }
                }
            }
        }
        // Result of the starting state (mouse at 1, cat at 2, mouse to move).
        return res[1][2][0];
    }
}
