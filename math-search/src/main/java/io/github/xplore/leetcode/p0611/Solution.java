package io.github.xplore.leetcode.p0611;

import java.util.*;
import java.math.*;

public class Solution {
 public int triangleNumber(int[] nums) {
  Arrays.sort(nums);int total=0;
  for(int largest=nums.length-1;largest>=2;largest--){
   int left=0,right=largest-1;
   while(left<right){
    if(nums[left]+nums[right]>nums[largest]){total+=right-left;right--;}
    else left++;
   }
  }
  return total;
 }
}
