package io.github.xplore.leetcode.p1728;

import java.util.*;
import java.math.*;

// Approach: Retrograde game analysis over states (mouse cell, cat cell, whose turn), starting from terminal states.
// A state the mouse cannot force to a win is a loss for it: endless play hits the turn limit, which counts as a cat win.
// Time: O(cells^2 * (catJump + mouseJump) * 4), Space: O(cells^2)
public class Solution {
    private static final byte UNKNOWN = 0;
    private static final byte MOUSE_WIN = 1;
    private static final byte CAT_WIN = 2;
    private static final int MOUSE_TURN = 0;
    private static final int CAT_TURN = 1;

    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        int rowCount = grid.length;
        int columnCount = grid[0].length();
        int cellCount = rowCount * columnCount;

        // Locate mouse, cat and food, and mark walls.
        boolean[] isWall = new boolean[cellCount];
        int mouseStart = 0;
        int catStart = 0;
        int foodCell = 0;
        for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                char symbol = grid[rowIndex].charAt(columnIndex);
                int cell = rowIndex * columnCount + columnIndex;
                if (symbol == '#') {
                    isWall[cell] = true;
                } else if (symbol == 'M') {
                    mouseStart = cell;
                } else if (symbol == 'C') {
                    catStart = cell;
                } else if (symbol == 'F') {
                    foodCell = cell;
                }
            }
        }

        // Precompute all cells reachable in one move (including staying) for each animal.
        int[][] mouseMoves = buildMoves(isWall, rowCount, columnCount, mouseJump);
        int[][] catMoves = buildMoves(isWall, rowCount, columnCount, catJump);

        // State index = (mouseCell * cellCount + catCell) * 2 + turn.
        int stateCount = cellCount * cellCount * 2;
        byte[] outcome = new byte[stateCount];
        int[] remainingMoves = new int[stateCount];
        int[] queue = new int[stateCount];
        int queueHead = 0;
        int queueTail = 0;

        // Initialise move counts and terminal states.
        for (int mouseCell = 0; mouseCell < cellCount; mouseCell++) {
            if (isWall[mouseCell]) {
                continue;
            }
            for (int catCell = 0; catCell < cellCount; catCell++) {
                if (isWall[catCell]) {
                    continue;
                }
                int baseState = (mouseCell * cellCount + catCell) * 2;
                remainingMoves[baseState + MOUSE_TURN] = mouseMoves[mouseCell].length;
                remainingMoves[baseState + CAT_TURN] = catMoves[catCell].length;
                byte terminalResult = UNKNOWN;
                if (mouseCell == catCell || catCell == foodCell) {
                    terminalResult = CAT_WIN;
                } else if (mouseCell == foodCell) {
                    terminalResult = MOUSE_WIN;
                }
                if (terminalResult != UNKNOWN) {
                    outcome[baseState + MOUSE_TURN] = terminalResult;
                    outcome[baseState + CAT_TURN] = terminalResult;
                    queue[queueTail++] = baseState + MOUSE_TURN;
                    queue[queueTail++] = baseState + CAT_TURN;
                }
            }
        }

        // Propagate known results backwards to predecessor states.
        while (queueHead < queueTail) {
            int state = queue[queueHead++];
            int turn = state & 1;
            int positionPair = state >> 1;
            int mouseCell = positionPair / cellCount;
            int catCell = positionPair % cellCount;
            byte result = outcome[state];
            int previousTurn = 1 - turn;
            byte previousMoverWins = previousTurn == MOUSE_TURN ? MOUSE_WIN : CAT_WIN;

            if (previousTurn == MOUSE_TURN) {
                // The mouse just moved here from one of its reachable cells.
                for (int previousMouse : mouseMoves[mouseCell]) {
                    int previousState = (previousMouse * cellCount + catCell) * 2 + MOUSE_TURN;
                    if (outcome[previousState] != UNKNOWN) {
                        continue;
                    }
                    if (result == previousMoverWins || --remainingMoves[previousState] == 0) {
                        outcome[previousState] = result;
                        queue[queueTail++] = previousState;
                    }
                }
            } else {
                // The cat just moved here from one of its reachable cells.
                for (int previousCat : catMoves[catCell]) {
                    int previousState = (mouseCell * cellCount + previousCat) * 2 + CAT_TURN;
                    if (outcome[previousState] != UNKNOWN) {
                        continue;
                    }
                    if (result == previousMoverWins || --remainingMoves[previousState] == 0) {
                        outcome[previousState] = result;
                        queue[queueTail++] = previousState;
                    }
                }
            }
        }

        // Mouse wins only if it can force reaching the food from the start state.
        int startState = (mouseStart * cellCount + catStart) * 2 + MOUSE_TURN;
        return outcome[startState] == MOUSE_WIN;
    }

    // For every open cell, list the cells reachable by one move of up to maxJump steps (staying allowed).
    private int[][] buildMoves(boolean[] isWall, int rowCount, int columnCount, int maxJump) {
        int cellCount = rowCount * columnCount;
        int[][] moves = new int[cellCount][];
        int[] rowStep = {1, -1, 0, 0};
        int[] columnStep = {0, 0, 1, -1};
        int[] buffer = new int[1 + 4 * maxJump];
        for (int cell = 0; cell < cellCount; cell++) {
            if (isWall[cell]) {
                moves[cell] = new int[0];
                continue;
            }
            int rowIndex = cell / columnCount;
            int columnIndex = cell % columnCount;
            int count = 0;
            buffer[count++] = cell;
            for (int direction = 0; direction < 4; direction++) {
                for (int distance = 1; distance <= maxJump; distance++) {
                    int nextRow = rowIndex + rowStep[direction] * distance;
                    int nextColumn = columnIndex + columnStep[direction] * distance;
                    if (nextRow < 0 || nextRow >= rowCount || nextColumn < 0 || nextColumn >= columnCount) {
                        break;
                    }
                    int nextCell = nextRow * columnCount + nextColumn;
                    if (isWall[nextCell]) {
                        break;
                    }
                    buffer[count++] = nextCell;
                }
            }
            moves[cell] = java.util.Arrays.copyOf(buffer, count);
        }
        return moves;
    }
}
