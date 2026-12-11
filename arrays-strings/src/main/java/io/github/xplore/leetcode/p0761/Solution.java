package io.github.xplore.leetcode.p0761;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public String makeLargestSpecial(String s) {
        int n = s.length();
        List<String> parts = new ArrayList<>();
        int bal = 0, start = 0;
        for (int i = 0; i < n; i++) {
            bal += s.charAt(i) == '1' ? 1 : -1;
            if (bal == 0) {
                parts.add("1" + makeLargestSpecial(s.substring(start + 1, i)) + "0");
                start = i + 1;
            }
        }
        if (parts.size() > 1) {
            Collections.sort(parts, Collections.reverseOrder());
        }
        StringBuilder sb = new StringBuilder(n);
        for (String p : parts) {
            sb.append(p);
        }
        return sb.toString();
    }
}
