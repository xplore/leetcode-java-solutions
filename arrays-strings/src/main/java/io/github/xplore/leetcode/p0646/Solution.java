package io.github.xplore.leetcode.p0646;

import java.util.*;
import java.math.*;

// Approach: greedy interval scheduling: sort pairs by end value and take every pair that starts after the last chosen end.
// Time: O(n log n), Space: O(1).
public class Solution {
 public int findLongestChain(int[][] pairs) {
  Arrays.sort(pairs,(first,second)->Integer.compare(first[1],second[1]));
  int end=Integer.MIN_VALUE,count=0;
  for(int[] pair:pairs)if(pair[0]>end){count++;end=pair[1];}
  return count;
 }
}
