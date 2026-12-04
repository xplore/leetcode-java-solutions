package io.github.xplore.leetcode.p0646;

import java.util.*;
import java.math.*;

public class Solution {
 public int findLongestChain(int[][] pairs) {
  Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
  int end=Integer.MIN_VALUE,count=0;
  for(int[] pair:pairs)if(pair[0]>end){count++;end=pair[1];}
  return count;
 }
}
