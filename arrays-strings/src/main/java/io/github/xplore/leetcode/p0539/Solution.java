package io.github.xplore.leetcode.p0539;

import java.util.*;
import java.math.*;

public class Solution {
 public int findMinDifference(List<String> timePoints) {
  if(timePoints.size()>1440)return 0;
  long[] seen=new long[23];
  for(String time:timePoints){
   int minute=((time.charAt(0)-'0')*10+time.charAt(1)-'0')*60
    +(time.charAt(3)-'0')*10+time.charAt(4)-'0';
   long bit=1L<<(minute&63);
   if((seen[minute>>>6]&bit)!=0)return 0;
   seen[minute>>>6]|=bit;
  }
  int first=-1,previous=-1,best=1440;
  for(int minute=0;minute<1440;minute++)
   if((seen[minute>>>6]&(1L<<(minute&63)))!=0){
    if(first<0)first=minute;else best=Math.min(best,minute-previous);
    previous=minute;
   }
  return Math.min(best,1440-previous+first);
 }
}
