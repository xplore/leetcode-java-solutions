package io.github.xplore.leetcode.p0621;

import java.util.*;
import java.math.*;

public class Solution {
 public int leastInterval(char[] tasks,int n) {
  int[] frequencies=new int[26];int maximum=0,ties=0;
  for(char task:tasks)maximum=Math.max(maximum,++frequencies[task-'A']);
  for(int count:frequencies)if(count==maximum)ties++;
  return Math.max(tasks.length,(maximum-1)*(n+1)+ties);
 }
}
