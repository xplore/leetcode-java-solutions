package io.github.xplore.leetcode.p0131;

import java.util.*;
import java.math.*;

// Approach: backtracking; cut a prefix that is a palindrome, then recurse on the rest.
// Time: O(n * 2^n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<String>> partition(String text) {
        List<List<String>> result = new ArrayList<>();
        build(text, 0, new ArrayList<>(), result);
        return result;
    }
    private void build(String text, int start, List<String> path, List<List<String>> result) {
        // Whole string consumed: record the partition.
        if (start == text.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < text.length(); end++) {
            // Only cut where the piece is a palindrome.
            if (!palindrome(text, start, end)) continue;
            path.add(text.substring(start, end + 1));
            build(text, end + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
    private boolean palindrome(String text, int left, int right) {
        while (left < right) if (text.charAt(left++) != text.charAt(right--)) return false;
        return true;
    }
}
