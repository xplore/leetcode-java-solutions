package io.github.xplore.leetcode.p0689;

import java.util.*;
import java.math.*;

// Approach: window sums, then for every possible middle window combine the best left window (prefix maximum) and the best right window (suffix maximum).
// Note: written in a compact style on one line.
// Time: O(n), Space: O(n).
public class Solution { public int[] maxSumOfThreeSubarrays(int[] nums, int windowLength) { int numsLength = nums.length; int middle = numsLength - windowLength + 1; int[] values = new int[middle]; int sum = 0; for (int numsIndex = 0; numsIndex < numsLength; numsIndex++) { sum += nums[numsIndex]; if (numsIndex >= windowLength) sum -= nums[numsIndex - windowLength]; if (numsIndex >= windowLength - 1) values[numsIndex - windowLength + 1] = sum; } int[] left = new int[middle]; int[] right = new int[middle]; int second = 0; for (int index = 0; index < middle; index++) { if (values[index] > values[second]) second = index; left[index] = second; } second = middle - 1; for (int index = middle - 1; index >= 0; index--) { if (values[index] >= values[second]) second = index; right[index] = second; } int best = -1; int[] res = new int[3]; for (int innerIndex = windowLength; innerIndex + windowLength < middle; innerIndex++) { int otherLeft = left[innerIndex - windowLength], otherRight = right[innerIndex + windowLength]; int target = values[otherLeft] + values[innerIndex] + values[otherRight]; if (target > best) { best = target; res[0] = otherLeft; res[1] = innerIndex; res[2] = otherRight; } } return res; } }
