package io.github.xplore.leetcode.p0211;

import java.util.*;
import java.math.*;

public class WordDictionary {
    private static class Node {
        Node[] children = new Node[26];
        boolean word;
    }
    private final Node root = new Node();
    public WordDictionary() {}
    public void addWord(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (node.children[index] == null) node.children[index] = new Node();
            node = node.children[index];
        }
        node.word = true;
    }
    public boolean search(String word) {
        return match(word, 0, root);
    }
    private boolean match(String word, int index, Node node) {
        for (int i = index; i < word.length(); i++) {
            char c = word.charAt(i);
            if (c == '.') {
                for (Node child : node.children) {
                    if (child != null && match(word, i + 1, child)) return true;
                }
                return false;
            }
            node = node.children[c - 'a'];
            if (node == null) return false;
        }
        return node.word;
    }
}
