package io.github.xplore.leetcode.p0540;

import java.util.*;
import java.math.*;

public class Solution {
 public int singleNonDuplicate(int[] nums) {
  int lo=0,hi=nums.length-1;
  while(lo<hi){
   int mid=(lo+hi)>>>1;mid&=~1;
   if(nums[mid]==nums[mid+1])lo=mid+2;else hi=mid;
  }
  return nums[lo];
 }
}
