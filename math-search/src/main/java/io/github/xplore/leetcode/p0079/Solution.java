package io.github.xplore.leetcode.p0079;

import java.util.*;
import java.math.*;

// Approach: DFS backtracking from each cell, with pruning.
// First check the board has enough of every letter, and search from the rarer end of the word.
// Visited cells are marked '#' while on the current path.
// Time: O(m*n*3^L), Space: O(L) recursion.
public class Solution {
    public boolean exist(char[][] board, String word) {
        // Quick rejection: the word is longer than the board.
        if (word.length() > board.length * board[0].length) return false;
        // Count letters on the board and make sure the word does not need more than exist.
        int[] frequency = new int[128];
        for (char[] row : board) for (char character : row) frequency[character]++;
        int[] needed = new int[128];
        for (int charIndex = 0; charIndex < word.length(); charIndex++) {
            char character = word.charAt(charIndex);
            if (++needed[character] > frequency[character]) return false;
        }
        // Start from the end whose letter is rarer on the board to prune faster.
        if (frequency[word.charAt(0)] > frequency[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }
        // Try every cell as the starting point.
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[0].length; column++) {
                if (search(board, word, row, column, 0)) return true;
            }
        }
        return false;
    }
    private boolean search(char[][] board, String word, int row, int column, int index) {
        // Out of bounds or mismatching letter: this path fails.
        if (row < 0 || row >= board.length || column < 0 || column >= board[0].length
                || board[row][column] != word.charAt(index)) return false;
        // Matched the last letter: found the word.
        if (index == word.length() - 1) return true;
        char original = board[row][column];
        // Mark visited, explore four neighbours, then restore the cell.
        board[row][column] = '#';
        boolean found = search(board, word, row - 1, column, index + 1)
                || search(board, word, row + 1, column, index + 1)
                || search(board, word, row, column - 1, index + 1)
                || search(board, word, row, column + 1, index + 1);
        board[row][column] = original;
        return found;
    }
}
