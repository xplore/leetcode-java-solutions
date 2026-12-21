package io.github.xplore.leetcode.p0539;

import java.util.*;
import java.math.*;

// Approach: mark every minute of the day in a bitset (more than 1440 times means a duplicate). Then scan minutes in order and track the smallest gap,
// including the wraparound gap across midnight.
// Time: O(n + 1440), Space: O(1).
public class Solution {
 public int findMinDifference(List<String> timePoints) {
  // Pigeonhole: more than 1440 times must repeat.
  if(timePoints.size()>1440)return 0;
  long[] seen=new long[23];
  for(String time:timePoints){
   int minute=((time.charAt(0)-'0')*10+time.charAt(1)-'0')*60
    +(time.charAt(3)-'0')*10+time.charAt(4)-'0';
   long bit=1L<<(minute&63);
   // Duplicate time: difference 0.
   if((seen[minute>>>6]&bit)!=0)return 0;
   seen[minute>>>6]|=bit;
  }
  int first=-1,previous=-1,best=1440;
  for(int minute=0;minute<1440;minute++)
   if((seen[minute>>>6]&(1L<<(minute&63)))!=0){
    if(first<0)first=minute;else best=Math.min(best,minute-previous);
    previous=minute;
   }
  // Also compare the last and first times across midnight.
  return Math.min(best,1440-previous+first);
 }
}
