package io.github.xplore.leetcode.p0611;

import java.util.*;
import java.math.*;

// Approach: sort, fix the longest side, and use two pointers: if left + right > largest then all indices between left and right also work.
// Time: O(n^2), Space: O(1).
public class Solution {
 public int triangleNumber(int[] nums) {
  Arrays.sort(nums);int total=0;
  for(int largest=nums.length-1;largest>=2;largest--){
   int left=0,right=largest-1;
   while(left<right){
    // All pairs (left..right-1, right) form triangles with the largest side.
    if(nums[left]+nums[right]>nums[largest]){total+=right-left;right--;}
    else left++;
   }
  }
  return total;
 }
}
