package io.github.xplore.leetcode.p0491;

import java.util.*;
import java.math.*;

// Approach: backtracking building non-decreasing sequences; at each level a bitset of used values avoids duplicate sequences.
// Time: O(2^n * n), Space: O(n).
public class Solution {
 public List<List<Integer>> findSubsequences(int[] nums) {
  List<List<Integer>> result=new ArrayList<>();
  search(nums,0,new int[nums.length],0,result);return result;
 }
 private void search(int[] nums,int start,int[] path,int length,List<List<Integer>> result){
  // Any chosen sequence of length >= 2 is a valid answer.
  if(length>=2){
   List<Integer> sequence=new ArrayList<>(length);
   for(int index=0;index<length;index++)sequence.add(path[index]);
   result.add(sequence);
  }
  // Values already used at this position (values are in [-100, 100]).
  long[] used=new long[4];
  for(int numIndex=start;numIndex<nums.length;numIndex++){
   int value=nums[numIndex],key=value+100;
   long bit=1L<<(key&63);
   // Skip decreasing choices and duplicates at this level.
   if((length>0 && value<path[length-1]) || (used[key>>>6]&bit)!=0)continue;
   used[key>>>6]|=bit;path[length]=value;
   search(nums,numIndex+1,path,length+1,result);
  }
 }
}
