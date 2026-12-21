package io.github.xplore.leetcode.p0621;

import java.util.*;
import java.math.*;

// Approach: math. The most frequent task defines (max - 1) full cycles of length n + 1, plus the tasks tied for the maximum in the final row.
// The answer is at least the number of tasks.
// Time: O(n), Space: O(1).
public class Solution {
 public int leastInterval(char[] tasks,int cooldown) {
  int[] frequencies=new int[26];int maximum=0,ties=0;
  for(char task:tasks)maximum=Math.max(maximum,++frequencies[task-'A']);
  for(int count:frequencies)if(count==maximum)ties++;
  return Math.max(tasks.length,(maximum-1)*(cooldown+1)+ties);
 }
}
