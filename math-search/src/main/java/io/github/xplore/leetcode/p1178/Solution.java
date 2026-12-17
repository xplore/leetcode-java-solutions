package io.github.xplore.leetcode.p1178;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        HashMap<Integer, Integer> cnt = new HashMap<>();
        for (String w : words) {
            int mask = 0;
            for (int i = 0; i < w.length(); i++) {
                mask |= 1 << (w.charAt(i) - 'a');
            }
            if (Integer.bitCount(mask) <= 7) {
                cnt.merge(mask, 1, Integer::sum);
            }
        }
        List<Integer> res = new ArrayList<>(puzzles.length);
        for (String p : puzzles) {
            int first = 1 << (p.charAt(0) - 'a');
            int rest = 0;
            for (int i = 1; i < p.length(); i++) {
                rest |= 1 << (p.charAt(i) - 'a');
            }
            int total = 0;
            int sub = rest;
            while (true) {
                Integer v = cnt.get(sub | first);
                if (v != null) {
                    total += v;
                }
                if (sub == 0) {
                    break;
                }
                sub = (sub - 1) & rest;
            }
            res.add(total);
        }
        return res;
    }
}
