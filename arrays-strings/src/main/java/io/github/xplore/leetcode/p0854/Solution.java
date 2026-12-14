package io.github.xplore.leetcode.p0854;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public int kSimilarity(String s1, String s2) {
        if (s1.equals(s2)) return 0;
        int n = s1.length();
        ArrayDeque<String> q = new ArrayDeque<>();
        HashSet<String> seen = new HashSet<>();
        q.add(s1);
        seen.add(s1);
        int steps = 0;
        while (!q.isEmpty()) {
            steps++;
            for (int sz = q.size(); sz > 0; sz--) {
                char[] c = q.poll().toCharArray();
                int i = 0;
                while (c[i] == s2.charAt(i)) i++;
                for (int j = i + 1; j < n; j++) {
                    if (c[j] == s2.charAt(i) && c[j] != s2.charAt(j)) {
                        char t = c[i]; c[i] = c[j]; c[j] = t;
                        String ns = new String(c);
                        if (ns.equals(s2)) return steps;
                        if (seen.add(ns)) q.add(ns);
                        t = c[i]; c[i] = c[j]; c[j] = t;
                    }
                }
            }
        }
        return -1;
    }
}
