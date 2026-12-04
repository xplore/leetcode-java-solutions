package io.github.xplore.leetcode.p0038;

import java.util.*;
import java.math.*;

public class Solution {
    public String countAndSay(int n) {
        String current = "1";
        for (int term = 1; term < n; term++) {
            StringBuilder next = new StringBuilder();
            for (int start = 0; start < current.length();) {
                int end = start + 1;
                while (end < current.length() && current.charAt(end) == current.charAt(start)) end++;
                next.append(end - start).append(current.charAt(start));
                start = end;
            }
            current = next.toString();
        }
        return current;
    }
}
