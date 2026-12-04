package io.github.xplore.leetcode.p0131;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        build(s, 0, new ArrayList<>(), result);
        return result;
    }
    private void build(String s, int start, List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (!palindrome(s, start, end)) continue;
            path.add(s.substring(start, end + 1));
            build(s, end + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
    private boolean palindrome(String s, int left, int right) {
        while (left < right) if (s.charAt(left++) != s.charAt(right--)) return false;
        return true;
    }
}
