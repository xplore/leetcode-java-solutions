package io.github.xplore.leetcode.p0698;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean canPartitionKSubsets(int[] nums,int k) {
  int total=0;for(int value:nums)total+=value;
  if(total%k!=0)return false;
  Arrays.sort(nums);int target=total/k;
  if(nums[nums.length-1]>target)return false;
  return search(nums,0,0,target,new boolean[1<<nums.length]);
 }
 private boolean search(int[] nums,int used,int current,int target,boolean[] failed){
  if(used==failed.length-1)return true;
  if(failed[used])return false;
  int previous=-1;
  for(int i=nums.length-1;i>=0;i--){
   int bit=1<<i;
   if((used&bit)!=0 || nums[i]==previous || current+nums[i]>target)continue;
   int next=current+nums[i];
   if(search(nums,used|bit,next==target?0:next,target,failed))return true;
   previous=nums[i];
   if(current==0)break;
  }
  failed[used]=true;return false;
 }
}
