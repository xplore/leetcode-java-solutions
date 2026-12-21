package io.github.xplore.leetcode.p0739;

import java.util.*;
import java.math.*;

// Approach: scan from the right and jump through already computed answers to find the next warmer day (amortised O(1)).
// Time: O(n), Space: O(n).
public class Solution {
 public int[] dailyTemperatures(int[] temperatures) {
  int temperaturesLength=temperatures.length,hottest=0;
  int[] answer=new int[temperaturesLength];
  for(int index=temperaturesLength-1;index>=0;index--){
   // Hottest so far: no warmer day after it.
   if(temperatures[index]>=hottest){hottest=temperatures[index];continue;}
   int next=index+1;
   // Skip ahead using the wait times of the days in between.
   while(temperatures[next]<=temperatures[index])next+=answer[next];
   answer[index]=next-index;
  }
  return answer;
 }
}
