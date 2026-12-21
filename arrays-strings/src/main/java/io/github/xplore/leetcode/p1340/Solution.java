package io.github.xplore.leetcode.p1340;

import java.util.*;
import java.math.*;

// Approach: for each index, the farthest jumps are blocked by the nearest taller (or equal) element on each side (monotonic stacks). Process indices from lowest to highest value so smaller reachable positions are already computed.
// Time: O(n log n + n*d), Space: O(n).
public class Solution {
    public int maxJumps(int[] arr, int distance) {
        int arrLength = arr.length;
        int[] memo = new int[arrLength];
        int[] stack = new int[arrLength];
        // left/right = nearest index that blocks jumps on each side.
        // process via recursion-free memo: compute reach of each index using sorted order
        // Use monotonic stacks to find nearest strictly-greater on each side
        int[] left = new int[arrLength];
        int[] right = new int[arrLength];
        int top = 0;
        // Monotonic stack from the left.
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            while (top > 0 && arr[stack[top - 1]] < arr[arrIndex]) top--;
            left[arrIndex] = top == 0 ? -1 : stack[top - 1];
            stack[top++] = arrIndex;
        }
        top = 0;
        // Monotonic stack from the right.
        for (int index = arrLength - 1; index >= 0; index--) {
            while (top > 0 && arr[stack[top - 1]] < arr[index]) top--;
            right[index] = top == 0 ? arrLength : stack[top - 1];
            stack[top++] = index;
        }
        // Sort indices by value (packed with the index).
        // visit indices in increasing value order via counting on sorted copy
        long[] keys = new long[arrLength];
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) keys[arrIndex] = ((long) arr[arrIndex] << 20) | arrIndex;
        java.util.Arrays.sort(keys);
        int ans = 1;
        // memo[i] = max number of indices visited starting at i.
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            int index = (int) (keys[arrIndex] & ((1 << 20) - 1));
            int best = 1;
            // Jump left up to distance, stopping at a blocker.
            int low = Math.max(left[index] + 1, index - distance);
            for (int innerIndex = index - 1; innerIndex >= low; innerIndex--) {
                if (memo[innerIndex] + 1 > best) best = memo[innerIndex] + 1;
            }
            // Jump right likewise.
            int high = Math.min(right[index] - 1, index + distance);
            for (int innerIndex = index + 1; innerIndex <= high; innerIndex++) {
                if (memo[innerIndex] + 1 > best) best = memo[innerIndex] + 1;
            }
            memo[index] = best;
            if (best > ans) ans = best;
        }
        return ans;
    }
}
