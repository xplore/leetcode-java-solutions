package io.github.xplore.leetcode.p0071;

import java.util.*;
import java.math.*;

public class Solution {
    public String simplifyPath(String path) {
        StringBuilder result = new StringBuilder();
        int[] starts = new int[path.length()];
        int depth = 0;
        for (int start = 0; start < path.length();) {
            while (start < path.length() && path.charAt(start) == '/') start++;
            int end = start;
            while (end < path.length() && path.charAt(end) != '/') end++;
            int length = end - start;
            if (length == 2 && path.charAt(start) == '.' && path.charAt(start + 1) == '.') {
                if (depth > 0) result.setLength(starts[--depth]);
            } else if (length > 0 && !(length == 1 && path.charAt(start) == '.')) {
                starts[depth++] = result.length();
                result.append('/').append(path, start, end);
            }
            start = end;
        }
        return result.length() == 0 ? "/" : result.toString();
    }
}
