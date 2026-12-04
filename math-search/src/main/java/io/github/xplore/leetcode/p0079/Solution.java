package io.github.xplore.leetcode.p0079;

import java.util.*;
import java.math.*;

public class Solution {
    public boolean exist(char[][] board, String word) {
        if (word.length() > board.length * board[0].length) return false;
        int[] frequency = new int[128];
        for (char[] row : board) for (char c : row) frequency[c]++;
        int[] needed = new int[128];
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (++needed[c] > frequency[c]) return false;
        }
        if (frequency[word.charAt(0)] > frequency[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[0].length; column++) {
                if (search(board, word, row, column, 0)) return true;
            }
        }
        return false;
    }
    private boolean search(char[][] board, String word, int row, int column, int index) {
        if (row < 0 || row >= board.length || column < 0 || column >= board[0].length
                || board[row][column] != word.charAt(index)) return false;
        if (index == word.length() - 1) return true;
        char original = board[row][column];
        board[row][column] = '#';
        boolean found = search(board, word, row - 1, column, index + 1)
                || search(board, word, row + 1, column, index + 1)
                || search(board, word, row, column - 1, index + 1)
                || search(board, word, row, column + 1, index + 1);
        board[row][column] = original;
        return found;
    }
}
