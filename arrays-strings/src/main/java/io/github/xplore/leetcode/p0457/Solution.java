package io.github.xplore.leetcode.p0457;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean circularArrayLoop(int[] nums) {
  for(int start=0;start<nums.length;start++){
   if(nums[start]==0)continue;
   boolean forward=nums[start]>0;
   int slow=start,fast=start;
   while(true){
    slow=advance(nums,slow,forward);
    fast=advance(nums,fast,forward);
    if(fast!=-1)fast=advance(nums,fast,forward);
    if(slow==-1 || fast==-1)break;
    if(slow==fast)return true;
   }
   int current=start;
   while(nums[current]!=0 && (nums[current]>0)==forward){
    int next=((current+nums[current])%nums.length+nums.length)%nums.length;
    nums[current]=0;current=next;
   }
  }
  return false;
 }
 private int advance(int[] nums,int index,boolean forward){
  if(index<0 || nums[index]==0 || (nums[index]>0)!=forward)return -1;
  int next=((index+nums[index])%nums.length+nums.length)%nums.length;
  return next==index?-1:next;
 }
}
