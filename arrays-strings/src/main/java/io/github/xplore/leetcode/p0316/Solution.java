package io.github.xplore.leetcode.p0316;

import java.util.*;
import java.math.*;

public class Solution {
    public String removeDuplicateLetters(String s) {
        int[] remaining = new int[26];
        for (int i = 0; i < s.length(); i++) remaining[s.charAt(i) - 'a']++;
        boolean[] used = new boolean[26];
        char[] stack = new char[26];
        int size = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            remaining[c - 'a']--;
            if (used[c - 'a']) continue;
            while (size > 0 && stack[size - 1] > c && remaining[stack[size - 1] - 'a'] > 0) {
                used[stack[--size] - 'a'] = false;
            }
            stack[size++] = c;
            used[c - 'a'] = true;
        }
        return new String(stack, 0, size);
    }
}
