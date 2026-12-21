package io.github.xplore.leetcode.p0473;

import java.util.*;
import java.math.*;

// Approach: backtracking; place sticks (longest first) onto 4 sides, pruning duplicates states and sides that overflow the target length.
// Time: O(4^n) worst case, Space: O(n).
public class Solution {
 public boolean makesquare(int[] matchsticks) {
  if(matchsticks.length<4)return false;
  int total=0;for(int length:matchsticks)total+=length;
  // Total length must divide evenly into 4 sides.
  if(total%4!=0)return false;
  Arrays.sort(matchsticks);
  int target=total/4;
  if(matchsticks[matchsticks.length-1]>target)return false;
  return place(matchsticks,matchsticks.length-1,new int[4],target);
 }
 private boolean place(int[] sticks,int index,int[] sides,int target){
  if(index<0)return true;
  // Try to put the stick on each side.
  for(int side=0;side<4;side++){
   // Skip a side whose current length equals an earlier one (same situation).
   boolean duplicate=false;
   for(int previous=0;previous<side;previous++)
    if(sides[previous]==sides[side]){duplicate=true;break;}
   if(duplicate || sides[side]+sticks[index]>target)continue;
   sides[side]+=sticks[index];
   if(place(sticks,index-1,sides,target))return true;
   sides[side]-=sticks[index];
   // An empty side failed: other empty sides will fail too.
   if(sides[side]==0)break;
  }
  return false;
 }
}
