package io.github.xplore.leetcode.p0090;

import java.util.*;
import java.math.*;

// Approach: sort, then backtrack; skip a value equal to the previous one at the same recursion level to avoid duplicate subsets.
// Time: O(n * 2^n), Space: O(n).
import java.util.*;
public class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        build(nums, 0, new ArrayList<>(), result);
        return result;
    }
    private void build(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        // Every path is a valid subset.
        result.add(new ArrayList<>(path));
        for (int numIndex = start; numIndex < nums.length; numIndex++) {
            // Skip duplicates at the same depth.
            if (numIndex > start && nums[numIndex] == nums[numIndex - 1]) continue;
            path.add(nums[numIndex]);
            build(nums, numIndex + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
