package io.github.xplore.leetcode.p0179;

import java.util.*;
import java.math.*;

// Approach: sort the numbers as strings with a custom order: a goes before b if a+b > b+a.
// The comparator compares the concatenations character by character without building them.
// Time: O(n log n * L), Space: O(n).
import java.util.Arrays;
public class Solution {
    public String largestNumber(int[] nums) {
        String[] values = new String[nums.length];
        int length = 0;
        for (int numIndex = 0; numIndex < nums.length; numIndex++) {
            values[numIndex] = Integer.toString(nums[numIndex]);
            length += values[numIndex].length();
        }
        // Compare (left + right) with (right + left) lazily; larger concatenation first.
        Arrays.sort(values, (leftText, rightText) -> {
            for (int index = 0; index < leftText.length() + rightText.length(); index++) {
                char first = index < leftText.length() ? leftText.charAt(index) : rightText.charAt(index - leftText.length());
                char second = index < rightText.length() ? rightText.charAt(index) : leftText.charAt(index - rightText.length());
                if (first != second) return second - first;
            }
            return 0;
        });
        // All zeros: the answer is just "0".
        if (values[0].equals("0")) return "0";
        StringBuilder result = new StringBuilder(length);
        for (String value : values) result.append(value);
        return result.toString();
    }
}
