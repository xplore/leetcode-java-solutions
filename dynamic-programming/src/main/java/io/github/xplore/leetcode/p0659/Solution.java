package io.github.xplore.leetcode.p0659;

import java.util.*;
import java.math.*;

// Approach: greedy over groups of equal values. Track how many sequences of length 1, 2 and 3+ currently end at the previous value; extend the shorter ones first.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean isPossible(int[] nums) {
  int one=0,two=0,longer=0,previous=0,index=0;
  while(index<nums.length){
   int value=nums[index],start=index;
   while(index<nums.length && nums[index]==value)index++;
   int count=index-start;
   // A gap in values: no sequence may remain shorter than 3.
   if(start==0 || value!=previous+1){
    if(one!=0 || two!=0)return false;
    one=count;two=0;longer=0;
   }else{
    // Each existing short sequence must be extended by this value.
    if(count<one+two)return false;
    // Extend the longer sequences and, if needed, the ones of length 2.
    int newLonger=two+Math.min(longer,count-one-two);
    // Leftover copies start new sequences.
    int newOne=Math.max(0,count-one-two-longer);
    two=one;one=newOne;longer=newLonger;
   }
   previous=value;
  }
  return one==0 && two==0;
 }
}
