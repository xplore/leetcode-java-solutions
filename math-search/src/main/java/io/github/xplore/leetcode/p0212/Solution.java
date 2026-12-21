package io.github.xplore.leetcode.p0212;

import java.util.*;
import java.math.*;

// Approach: build a trie of all words, then DFS from every cell following the trie.
// Found words are stored in the node and removed after use; exhausted branches are pruned from the trie.
// Time: O(m*n*3^L), Space: O(total word letters).
import java.util.*;
public class Solution {
    private static class Node {
        Node[] children = new Node[26];
        String word;
        int childCount;
    }
    public List<String> findWords(char[][] board, String[] words) {
        // Build the trie; each end node stores its whole word.
        Node root = new Node();
        for (String word : words) {
            Node node = root;
            for (int charIndex = 0; charIndex < word.length(); charIndex++) {
                int index = word.charAt(charIndex) - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new Node();
                    node.childCount++;
                }
                node = node.children[index];
            }
            node.word = word;
        }
        // Start the DFS from every cell.
        List<String> result = new ArrayList<>();
        for (int rowIndex = 0; rowIndex < board.length; rowIndex++) {
            for (int columnIndex = 0; columnIndex < board[0].length; columnIndex++) search(board, rowIndex, columnIndex, root, result);
        }
        return result;
    }
    private void search(char[][] board, int row, int column, Node parent, List<String> result) {
        // Out of bounds or already on the current path.
        if (row < 0 || row >= board.length || column < 0 || column >= board[0].length || board[row][column] == '#') return;
        char letter = board[row][column];
        int index = letter - 'a';
        Node node = parent.children[index];
        if (node == null) return;
        // A word ends here: record it once.
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }
        // Mark visited, explore four neighbours, restore.
        board[row][column] = '#';
        search(board, row - 1, column, node, result);
        search(board, row + 1, column, node, result);
        search(board, row, column - 1, node, result);
        search(board, row, column + 1, node, result);
        board[row][column] = letter;
        // Prune dead branches so the search gets faster.
        if (node.childCount == 0 && node.word == null) {
            parent.children[index] = null;
            parent.childCount--;
        }
    }
}
