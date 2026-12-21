package io.github.xplore.leetcode.p0975;

import java.util.*;
import java.math.*;

// Approach: for each index find the next index reachable by an odd jump (smallest value >= arr[i], ties by smallest index) and an even jump (largest value <= arr[i]),
// using sorted order and a monotonic stack. Then DP backwards: can index i reach the end starting with an odd jump?
// Time: O(n log n), Space: O(n).
import java.util.*;

public class Solution {
    public int oddEvenJumps(int[] arr) {
        int arrLength = arr.length;
        long[] keys = new long[arrLength];
        // Sort by (value, index) packed in a long.
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) keys[arrIndex] = ((long) arr[arrIndex] << 20) | arrIndex;
        Arrays.sort(keys);
        int[] odd = new int[arrLength];
        int[] even = new int[arrLength];
        Arrays.fill(odd, -1);
        Arrays.fill(even, -1);
        int[] stack = new int[arrLength];
        int stackSize = 0;
        // Odd jumps: for each index the next larger-or-equal value with the smallest later index.
        // odd jump: smallest value >= arr[i], smallest index
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            int index = (int) (keys[arrIndex] & 0xFFFFF);
            while (stackSize > 0 && stack[stackSize - 1] < index) odd[stack[--stackSize]] = index;
            stack[stackSize++] = index;
        }
        // Even jumps: sort by descending value and repeat.
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) keys[arrIndex] = ((long) (100000 - arr[arrIndex]) << 20) | arrIndex;
        Arrays.sort(keys);
        stackSize = 0;
        // even jump: largest value <= arr[i], smallest index
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            int index = (int) (keys[arrIndex] & 0xFFFFF);
            while (stackSize > 0 && stack[stackSize - 1] < index) even[stack[--stackSize]] = index;
            stack[stackSize++] = index;
        }
        // higher[i] / lower[i] = reaching the end when the next jump is odd / even.
        boolean[] higher = new boolean[arrLength];
        boolean[] lower = new boolean[arrLength];
        higher[arrLength - 1] = true;
        lower[arrLength - 1] = true;
        // Start counting from the last index, going backwards.
        int ans = 1;
        for (int index = arrLength - 2; index >= 0; index--) {
            if (odd[index] >= 0) higher[index] = lower[odd[index]];
            if (even[index] >= 0) lower[index] = higher[even[index]];
            if (higher[index]) ans++;
        }
        return ans;
    }
}
