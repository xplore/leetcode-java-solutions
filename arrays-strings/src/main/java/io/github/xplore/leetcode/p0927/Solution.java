package io.github.xplore.leetcode.p0927;

import java.util.*;
import java.math.*;

// Approach: all three parts must contain the same number of 1s and the same binary pattern.
// Locate the first 1 of each part, compare the three suffix patterns (including trailing zeros taken from the end).
// Time: O(n), Space: O(1).
public class Solution {
    public int[] threeEqualParts(int[] arr) {
        // Count 1s; each part needs the same number.
        int arrLength = arr.length, ones = 0;
        for (int toNode : arr) ones += toNode;
        if (ones == 0) return new int[]{0, arrLength - 1};
        if (ones % 3 != 0) return new int[]{-1, -1};
        int per = ones / 3;
        int firstIndex = -1, secondIndex = -1, otherThirdIndex = -1, count = 0;
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            if (arr[arrIndex] == 1) {
                count++;
                if (count == 1) firstIndex = arrIndex;
                else if (count == per + 1) secondIndex = arrIndex;
                else if (count == 2 * per + 1) otherThirdIndex = arrIndex;
            }
        }
        // Length of the pattern from the third part's first 1 to the end (trailing zeros included).
        int len = arrLength - otherThirdIndex;
        if (firstIndex + len > secondIndex || secondIndex + len > otherThirdIndex) return new int[]{-1, -1};
        // All three parts must be identical.
        for (int thirdIndex = 0; thirdIndex < len; thirdIndex++) {
            if (arr[firstIndex + thirdIndex] != arr[secondIndex + thirdIndex] || arr[secondIndex + thirdIndex] != arr[otherThirdIndex + thirdIndex]) return new int[]{-1, -1};
        }
        return new int[]{firstIndex + len - 1, secondIndex + len};
    }
}
