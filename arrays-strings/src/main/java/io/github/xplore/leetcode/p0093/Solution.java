package io.github.xplore.leetcode.p0093;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        build(s, 0, 0, new StringBuilder(15), result);
        return result;
    }
    private void build(String s, int start, int parts, StringBuilder address, List<String> result) {
        int remaining = s.length() - start, slots = 4 - parts;
        if (remaining < slots || remaining > 3 * slots) return;
        if (parts == 4) {
            result.add(address.toString());
            return;
        }
        int originalLength = address.length(), value = 0;
        for (int end = start; end < s.length() && end < start + 3; end++) {
            if (end > start && s.charAt(start) == '0') break;
            value = value * 10 + s.charAt(end) - '0';
            if (value > 255) break;
            if (parts > 0) address.append('.');
            address.append(s, start, end + 1);
            build(s, end + 1, parts + 1, address, result);
            address.setLength(originalLength);
        }
    }
}
