package io.github.xplore.leetcode.p0636;

import java.util.*;
import java.math.*;

// Approach: stack of running function ids with the previous timestamp; time between events is credited to the function on top.
// Time: O(n), Space: O(n).
public class Solution {
 public int[] exclusiveTime(int functionCount,List<String> logs) {
  int[] result=new int[functionCount],stack=new int[logs.size()/2];
  int size=0,previous=0;
  for(String log:logs){
   int index=0,identifier=0,time=0;
   while(log.charAt(index)!=':')identifier=identifier*10+log.charAt(index++)-'0';
   boolean start=log.charAt(index+1)=='s';
   index=log.indexOf(':',index+1)+1;
   while(index<log.length())time=time*10+log.charAt(index++)-'0';
   // Start: credit the time since the last event to the function that was running.
   if(start){
    if(size>0)result[stack[size-1]]+=time-previous;
    stack[size++]=identifier;previous=time;
   }else{
    // End: credit the time (inclusive) to this function.
    result[stack[--size]]+=time-previous+1;previous=time+1;
   }
  }
  return result;
 }
}
