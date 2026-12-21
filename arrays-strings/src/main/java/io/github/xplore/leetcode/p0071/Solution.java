package io.github.xplore.leetcode.p0071;

import java.util.*;
import java.math.*;

// Approach: build the canonical path while remembering where each directory name starts.
// '..' truncates the result back to the previous directory; '.' and empty parts are ignored.
// Time: O(n), Space: O(n).
public class Solution {
    public String simplifyPath(String path) {
        StringBuilder result = new StringBuilder();
        // starts[i] = length of the result before directory i was appended (to pop it on '..').
        int[] starts = new int[path.length()];
        int depth = 0;
        for (int start = 0; start < path.length();) {
            // Skip slashes, then find the end of the next name.
            while (start < path.length() && path.charAt(start) == '/') start++;
            int end = start;
            while (end < path.length() && path.charAt(end) != '/') end++;
            int length = end - start;
            // '..': go up one directory if there is one.
            if (length == 2 && path.charAt(start) == '.' && path.charAt(start + 1) == '.') {
                if (depth > 0) result.setLength(starts[--depth]);
            // A real directory name (not empty and not '.'): append '/name'.
            } else if (length > 0 && !(length == 1 && path.charAt(start) == '.')) {
                starts[depth++] = result.length();
                result.append('/').append(path, start, end);
            }
            start = end;
        }
        return result.length() == 0 ? "/" : result.toString();
    }
}
