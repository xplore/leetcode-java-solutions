package io.github.xplore.leetcode.p0477;

import java.util.*;
import java.math.*;

public class Solution {
 public int totalHammingDistance(int[] nums) {
  int total=0;
  for(int bit=0;bit<30;bit++){
   int ones=0;
   for(int value:nums)ones+=(value>>>bit)&1;
   total+=ones*(nums.length-ones);
  }
  return total;
 }
}
