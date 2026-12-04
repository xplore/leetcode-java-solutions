package io.github.xplore.leetcode.p0318;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxProduct(String[] words) {
        int[] masks = new int[words.length];
        int best = 0;
        for (int i = 0; i < words.length; i++) {
            for (int c = 0; c < words[i].length(); c++) masks[i] |= 1 << (words[i].charAt(c) - 'a');
            for (int j = 0; j < i; j++) {
                if ((masks[i] & masks[j]) == 0) best = Math.max(best, words[i].length() * words[j].length());
            }
        }
        return best;
    }
}
