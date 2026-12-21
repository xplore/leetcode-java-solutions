package io.github.xplore.leetcode.p0208;

import java.util.*;
import java.math.*;

// Approach: trie with 26 children per node and a flag marking the end of a word.
// Time: O(L) per operation, Space: O(total characters).
public class Trie {
    private static class Node {
        Node[] children = new Node[26];
        boolean word;
    }
    private final Node root = new Node();
    public Trie() {}
    public void insert(String word) {
        // Walk/create one node per character.
        Node node = root;
        for (int charIndex = 0; charIndex < word.length(); charIndex++) {
            int index = word.charAt(charIndex) - 'a';
            if (node.children[index] == null) node.children[index] = new Node();
            node = node.children[index];
        }
        // Mark the end of a complete word.
        node.word = true;
    }
    public boolean search(String word) {
        Node node = find(word);
        // A full word must end at a flagged node.
        return node != null && node.word;
    }
    public boolean startsWith(String prefix) {
        // A prefix only needs the path to exist.
        return find(prefix) != null;
    }
    // Follow the path for the given text, or return null if it breaks.
    private Node find(String text) {
        Node node = root;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            node = node.children[text.charAt(charIndex) - 'a'];
            if (node == null) return null;
        }
        return node;
    }
}
