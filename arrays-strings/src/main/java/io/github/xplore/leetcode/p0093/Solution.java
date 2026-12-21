package io.github.xplore.leetcode.p0093;

import java.util.*;
import java.math.*;

// Approach: backtracking over the 4 parts of an IP address (1-3 digits each, 0-255, no leading zeros).
// Pruning: remaining digits must fit between 1 and 3 per remaining part.
// Time: O(1) (bounded by 3^4), Space: O(1).
import java.util.*;
public class Solution {
    public List<String> restoreIpAddresses(String text) {
        List<String> result = new ArrayList<>();
        build(text, 0, 0, new StringBuilder(15), result);
        return result;
    }
    private void build(String text, int start, int parts, StringBuilder address, List<String> result) {
        int remaining = text.length() - start, slots = 4 - parts;
        // Impossible to split the rest into the remaining parts.
        if (remaining < slots || remaining > 3 * slots) return;
        // Four parts used and all digits consumed: record the address.
        if (parts == 4) {
            result.add(address.toString());
            return;
        }
        int originalLength = address.length(), value = 0;
        for (int end = start; end < text.length() && end < start + 3; end++) {
            // No leading zeros.
            if (end > start && text.charAt(start) == '0') break;
            value = value * 10 + text.charAt(end) - '0';
            // Each part is at most 255.
            if (value > 255) break;
            // Add the part (with a dot separator), recurse, then undo.
            if (parts > 0) address.append('.');
            address.append(text, start, end + 1);
            build(text, end + 1, parts + 1, address, result);
            address.setLength(originalLength);
        }
    }
}
