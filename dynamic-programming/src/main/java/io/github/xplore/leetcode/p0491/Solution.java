package io.github.xplore.leetcode.p0491;

import java.util.*;
import java.math.*;

public class Solution {
 public List<List<Integer>> findSubsequences(int[] nums) {
  List<List<Integer>> result=new ArrayList<>();
  search(nums,0,new int[nums.length],0,result);return result;
 }
 private void search(int[] nums,int start,int[] path,int length,List<List<Integer>> result){
  if(length>=2){
   List<Integer> sequence=new ArrayList<>(length);
   for(int i=0;i<length;i++)sequence.add(path[i]);
   result.add(sequence);
  }
  long[] used=new long[4];
  for(int i=start;i<nums.length;i++){
   int value=nums[i],key=value+100;
   long bit=1L<<(key&63);
   if((length>0 && value<path[length-1]) || (used[key>>>6]&bit)!=0)continue;
   used[key>>>6]|=bit;path[length]=value;
   search(nums,i+1,path,length+1,result);
  }
 }
}
