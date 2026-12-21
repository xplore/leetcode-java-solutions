package io.github.xplore.leetcode.p0038;

import java.util.*;
import java.math.*;

// Approach: build the sequence term by term (run-length encoding of the previous term).
// Time: O(total length of all terms), Space: O(length of the term).
public class Solution {
    public String countAndSay(int termCount) {
        String current = "1";
        // Generate term 2, 3, ..., n from the previous term.
        for (int term = 1; term < termCount; term++) {
            StringBuilder next = new StringBuilder();
            // Walk through runs of equal digits.
            for (int start = 0; start < current.length();) {
                int end = start + 1;
                // Extend the run while the same digit continues.
                while (end < current.length() && current.charAt(end) == current.charAt(start)) end++;
                // Append the run length followed by the digit.
                next.append(end - start).append(current.charAt(start));
                start = end;
            }
            current = next.toString();
        }
        return current;
    }
}
