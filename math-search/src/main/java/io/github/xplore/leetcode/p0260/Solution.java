package io.github.xplore.leetcode.p0260;

import java.util.*;
import java.math.*;

// Approach: XOR everything to get a ^ b; split numbers by one differing bit; XOR each group to isolate a and b.
// Time: O(n), Space: O(1).
public class Solution {
    public int[] singleNumber(int[] nums) {
        int difference = 0;
        for (int value : nums) difference ^= value;
        // Lowest set bit where the two unique numbers differ.
        int bit = difference & -difference;
        int first = 0;
        // XOR of the group with that bit set gives the first unique number.
        for (int value : nums) if ((value & bit) != 0) first ^= value;
        return new int[]{first, difference ^ first};
    }
}
