package io.github.xplore.leetcode.p0739;

import java.util.*;
import java.math.*;

public class Solution {
 public int[] dailyTemperatures(int[] temperatures) {
  int n=temperatures.length,hottest=0;
  int[] answer=new int[n];
  for(int i=n-1;i>=0;i--){
   if(temperatures[i]>=hottest){hottest=temperatures[i];continue;}
   int next=i+1;
   while(temperatures[next]<=temperatures[i])next+=answer[next];
   answer[i]=next-i;
  }
  return answer;
 }
}
