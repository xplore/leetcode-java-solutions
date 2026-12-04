package io.github.xplore.leetcode.p0665;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean checkPossibility(int[] nums) {
  int previous=nums[0];boolean changed=false;
  for(int i=1;i<nums.length;i++){
   if(nums[i]>=previous){previous=nums[i];continue;}
   if(changed)return false;
   changed=true;
   if(i==1 || nums[i]>=nums[i-2])previous=nums[i];
  }
  return true;
 }
}
