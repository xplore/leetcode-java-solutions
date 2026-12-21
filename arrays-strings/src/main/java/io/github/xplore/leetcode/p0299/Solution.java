package io.github.xplore.leetcode.p0299;

import java.util.*;
import java.math.*;

// Approach: single pass with a balance array of digit counts.
// Equal digits are bulls; otherwise a cow is counted when a digit was seen on the other side earlier.
// Time: O(n), Space: O(1).
public class Solution {
    public String getHint(String secret, String guess) {
        int bulls = 0, cows = 0;
        int[] balance = new int[10];
        for (int charIndex = 0; charIndex < secret.length(); charIndex++) {
            int first = secret.charAt(charIndex) - '0', second = guess.charAt(charIndex) - '0';
            if (first == second) bulls++;
            else {
                // A secret digit seen earlier as an unmatched guess digit forms a cow.
                if (balance[first] < 0) cows++;
                // A guess digit seen earlier as an unmatched secret digit forms a cow.
                if (balance[second] > 0) cows++;
                balance[first]++;
                balance[second]--;
            }
        }
        return bulls + "A" + cows + "B";
    }
}
