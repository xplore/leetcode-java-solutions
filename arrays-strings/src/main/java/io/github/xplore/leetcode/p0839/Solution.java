package io.github.xplore.leetcode.p0839;

import java.util.*;
import java.math.*;

// Approach: union-find over strings; two strings are similar if they differ in at most two positions (anagrams of each other).
// Time: O(n^2 * L), Space: O(n).
public class Solution {
    private int[] parent;

    private int find(int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    public int numSimilarGroups(String[] strs) {
        int strsLength = strs.length;
        parent = new int[strsLength];
        for (int strsIndex = 0; strsIndex < strsLength; strsIndex++) parent[strsIndex] = strsIndex;
        int groups = strsLength;
        for (int strsIndex = 0; strsIndex < strsLength; strsIndex++) {
            for (int innerIndex = strsIndex + 1; innerIndex < strsLength; innerIndex++) {
                int first = find(strsIndex), second = find(innerIndex);
                if (first == second) continue;
                if (similar(strs[strsIndex], strs[innerIndex])) {
                    parent[first] = second;
                    groups--;
                }
            }
        }
        return groups;
    }

    // Similar if at most two characters differ (strings are anagrams by the problem statement).
    private boolean similar(String text, String otherText) {
        int diff = 0;
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            if (text.charAt(charIndex) != otherText.charAt(charIndex) && ++diff > 2) return false;
        }
        return true;
    }
}
