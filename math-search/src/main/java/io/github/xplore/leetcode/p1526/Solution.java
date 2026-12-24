package io.github.xplore.leetcode.p1526;

import java.util.*;
import java.math.*;

// Approach: Each rise from one element to the next needs that many new increments to start; falls are free.
// So the answer is the first value plus the sum of all positive differences between neighbours.
// Time: O(n), Space: O(1)
public class Solution {
    public int minNumberOperations(int[] target) {
        // Building the first element from zero needs target[0] operations
        int operationCount = target[0];

        // Every increase over the previous element needs extra operations that start at this index
        for (int position = 1; position < target.length; position++) {
            if (target[position] > target[position - 1]) {
                operationCount += target[position] - target[position - 1];
            }
        }
        return operationCount;
    }
}
