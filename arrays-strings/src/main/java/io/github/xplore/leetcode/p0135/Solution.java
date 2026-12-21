package io.github.xplore.leetcode.p0135;

import java.util.*;
import java.math.*;

// Approach: single pass over slopes, no extra array.
// Rising run: give increasing candies. Falling run: grow the descent; if the descent becomes longer than the earlier peak, the peak needs one more.
// Time: O(n), Space: O(1).
public class Solution {
    public int candy(int[] ratings) {
        int total = 1, rising = 0, falling = 0, peak = 0;
        for (int ratingIndex = 1; ratingIndex < ratings.length; ratingIndex++) {
            // Going up: candy increases by one each step.
            if (ratings[ratingIndex] > ratings[ratingIndex - 1]) {
                rising++;
                peak = rising;
                falling = 0;
                total += rising + 1;
            // Equal ratings: reset (can fall back to a single candy).
            } else if (ratings[ratingIndex] == ratings[ratingIndex - 1]) {
                rising = 0;
                falling = 0;
                peak = 0;
                total++;
            // Going down: this child gets 'falling + 1'; the peak is adjusted only when it is not tall enough.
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
