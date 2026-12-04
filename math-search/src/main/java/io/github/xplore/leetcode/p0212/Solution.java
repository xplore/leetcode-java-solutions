package io.github.xplore.leetcode.p0212;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    private static class Node {
        Node[] children = new Node[26];
        String word;
        int childCount;
    }
    public List<String> findWords(char[][] board, String[] words) {
        Node root = new Node();
        for (String word : words) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                if (node.children[index] == null) {
                    node.children[index] = new Node();
                    node.childCount++;
                }
                node = node.children[index];
            }
            node.word = word;
        }
        List<String> result = new ArrayList<>();
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) search(board, r, c, root, result);
        }
        return result;
    }
    private void search(char[][] board, int r, int c, Node parent, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] == '#') return;
        char letter = board[r][c];
        int index = letter - 'a';
        Node node = parent.children[index];
        if (node == null) return;
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }
        board[r][c] = '#';
        search(board, r - 1, c, node, result);
        search(board, r + 1, c, node, result);
        search(board, r, c - 1, node, result);
        search(board, r, c + 1, node, result);
        board[r][c] = letter;
        if (node.childCount == 0 && node.word == null) {
            parent.children[index] = null;
            parent.childCount--;
        }
    }
}
