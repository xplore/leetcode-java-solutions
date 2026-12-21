package io.github.xplore.leetcode.p0211;

import java.util.*;
import java.math.*;

// Approach: trie; '.' matches any letter, so search branches into all children recursively.
// Time: O(L) to add, up to O(26^L) worst case to search, Space: O(total characters).
public class WordDictionary {
    private static class Node {
        Node[] children = new Node[26];
        boolean word;
    }
    private final Node root = new Node();
    public WordDictionary() {}
    public void addWord(String word) {
        // Create the path of nodes for the word.
        Node node = root;
        for (int charIndex = 0; charIndex < word.length(); charIndex++) {
            int index = word.charAt(charIndex) - 'a';
            if (node.children[index] == null) node.children[index] = new Node();
            node = node.children[index];
        }
        node.word = true;
    }
    public boolean search(String word) {
        return match(word, 0, root);
    }
    private boolean match(String word, int index, Node node) {
        for (int charIndex = index; charIndex < word.length(); charIndex++) {
            char character = word.charAt(charIndex);
            // Wildcard: try every child for the rest of the word.
            if (character == '.') {
                for (Node child : node.children) {
                    if (child != null && match(word, charIndex + 1, child)) return true;
                }
                return false;
            }
            // Normal letter: follow the matching child.
            node = node.children[character - 'a'];
            if (node == null) return false;
        }
        return node.word;
    }
}
