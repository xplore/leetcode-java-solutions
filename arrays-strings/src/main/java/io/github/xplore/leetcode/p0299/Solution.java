package io.github.xplore.leetcode.p0299;

import java.util.*;
import java.math.*;

public class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0, cows = 0;
        int[] balance = new int[10];
        for (int i = 0; i < secret.length(); i++) {
            int first = secret.charAt(i) - '0', second = guess.charAt(i) - '0';
            if (first == second) bulls++;
            else {
                if (balance[first] < 0) cows++;
                if (balance[second] > 0) cows++;
                balance[first]++;
                balance[second]--;
            }
        }
        return bulls + "A" + cows + "B";
    }
}
