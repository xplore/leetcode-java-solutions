package io.github.xplore.leetcode.p0179;

import java.util.*;
import java.math.*;

import java.util.Arrays;
public class Solution {
    public String largestNumber(int[] nums) {
        String[] values = new String[nums.length];
        int length = 0;
        for (int i = 0; i < nums.length; i++) {
            values[i] = Integer.toString(nums[i]);
            length += values[i].length();
        }
        Arrays.sort(values, (a, b) -> {
            for (int i = 0; i < a.length() + b.length(); i++) {
                char first = i < a.length() ? a.charAt(i) : b.charAt(i - a.length());
                char second = i < b.length() ? b.charAt(i) : a.charAt(i - b.length());
                if (first != second) return second - first;
            }
            return 0;
        });
        if (values[0].equals("0")) return "0";
        StringBuilder result = new StringBuilder(length);
        for (String value : values) result.append(value);
        return result.toString();
    }
}
