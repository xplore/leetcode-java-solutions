package io.github.xplore.leetcode.p0135;

import java.util.*;
import java.math.*;

public class Solution {
    public int candy(int[] ratings) {
        int total = 1, rising = 0, falling = 0, peak = 0;
        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                rising++;
                peak = rising;
                falling = 0;
                total += rising + 1;
            } else if (ratings[i] == ratings[i - 1]) {
                rising = 0;
                falling = 0;
                peak = 0;
                total++;
            } else {
                rising = 0;
                falling++;
                total += falling + 1;
                if (peak >= falling) total--;
            }
        }
        return total;
    }
}
