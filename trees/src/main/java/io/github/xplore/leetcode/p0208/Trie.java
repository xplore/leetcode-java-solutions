package io.github.xplore.leetcode.p0208;

import java.util.*;
import java.math.*;

public class Trie {
    private static class Node {
        Node[] children = new Node[26];
        boolean word;
    }
    private final Node root = new Node();
    public Trie() {}
    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';
            if (node.children[index] == null) node.children[index] = new Node();
            node = node.children[index];
        }
        node.word = true;
    }
    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.word;
    }
    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }
    private Node find(String text) {
        Node node = root;
        for (int i = 0; i < text.length(); i++) {
            node = node.children[text.charAt(i) - 'a'];
            if (node == null) return null;
        }
        return node;
    }
}
