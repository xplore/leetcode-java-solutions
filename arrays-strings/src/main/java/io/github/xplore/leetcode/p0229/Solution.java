package io.github.xplore.leetcode.p0229;

import java.util.*;
import java.math.*;

// Approach: Boyer-Moore voting for two candidates (elements appearing more than n/3 times).
// The second pass verifies the candidates.
// Time: O(n), Space: O(1).
import java.util.*;
public class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int first = 0, second = 1, firstCount = 0, secondCount = 0;
        // Pass 1: find up to two candidates by cancelling out triples of distinct values.
        for (int value : nums) {
            if (value == first) firstCount++;
            else if (value == second) secondCount++;
            else if (firstCount == 0) { first = value; firstCount = 1; }
            else if (secondCount == 0) { second = value; secondCount = 1; }
            else { firstCount--; secondCount--; }
        }
        firstCount = 0;
        secondCount = 0;
        // Pass 2: count the real occurrences of each candidate.
        for (int value : nums) {
            if (value == first) firstCount++;
            else if (value == second) secondCount++;
        }
        List<Integer> result = new ArrayList<>(2);
        if (firstCount > nums.length / 3) result.add(first);
        if (secondCount > nums.length / 3) result.add(second);
        return result;
    }
}
