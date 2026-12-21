package io.github.xplore.leetcode.p0768;

import java.util.*;
import java.math.*;

// Approach: monotonic stack of chunk maxima. A smaller value merges the previous chunks whose maximum is greater than it, keeping the largest as the merged chunk's max.
// The stack size is the number of chunks.
// Time: O(n), Space: O(n).
public class Solution {
    public int maxChunksToSorted(int[] arr) {
        int[] stack = new int[arr.length];
        int top = 0;
        for (int value : arr) {
            // Value not smaller than the last chunk's max: new chunk.
            if (top == 0 || value >= stack[top - 1]) {
                stack[top++] = value;
            } else {
                // Merge all chunks with a larger max into one; push the merged max.
                int max = stack[--top];
                while (top > 0 && stack[top - 1] > value) {
                    top--;
                }
                stack[top++] = max;
            }
        }
        return top;
    }
}
