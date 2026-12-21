package io.github.xplore.leetcode.p0887;

import java.util.*;
import java.math.*;

// Approach: DP on moves: memo[e] = how many floors can be checked with e eggs in 'moves' drops.
// m[e] = m[e] + m[e-1] + 1; find the smallest number of moves reaching the number of floors.
// Time: O(eggs * answer), Space: O(eggs).
public class Solution {
    public int superEggDrop(int eggs, int floors) {
        int[] memo = new int[eggs + 1];
        int middle = 0;
        while (memo[eggs] < floors) {
            middle++;
            // With one more move: floors below (egg survives) + floors above (egg breaks) + this floor.
            for (int index = eggs; index >= 1; index--) memo[index] = memo[index] + memo[index - 1] + 1;
        }
        return middle;
    }
}
