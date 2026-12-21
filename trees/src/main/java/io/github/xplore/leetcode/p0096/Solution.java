package io.github.xplore.leetcode.p0096;

import java.util.*;
import java.math.*;

// Approach: closed form of the Catalan number via the recurrence C(i+1) = C(i) * 2 * (2i + 1) / (i + 2).
// Time: O(n), Space: O(1).
public class Solution {
    public int numTrees(int nodeCount) {
        long catalan = 1;
        for (int index = 0; index < nodeCount; index++) catalan = catalan * 2 * (2L * index + 1) / (index + 2);
        return (int) catalan;
    }
}
