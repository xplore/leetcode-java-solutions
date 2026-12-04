package io.github.xplore.leetcode.p0659;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean isPossible(int[] nums) {
  int one=0,two=0,longer=0,previous=0,index=0;
  while(index<nums.length){
   int value=nums[index],start=index;
   while(index<nums.length && nums[index]==value)index++;
   int count=index-start;
   if(start==0 || value!=previous+1){
    if(one!=0 || two!=0)return false;
    one=count;two=0;longer=0;
   }else{
    if(count<one+two)return false;
    int newLonger=two+Math.min(longer,count-one-two);
    int newOne=Math.max(0,count-one-two-longer);
    two=one;one=newOne;longer=newLonger;
   }
   previous=value;
  }
  return one==0 && two==0;
 }
}
