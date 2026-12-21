package io.github.xplore.leetcode.p0436;

import java.util.*;
import java.math.*;

// Approach: sort starts (packed with their indices in a long); binary search the first start >= each interval's end.
// Time: O(n log n), Space: O(n).
public class Solution {
 public int[] findRightInterval(int[][] intervals) {
  int intervalCount=intervals.length;long[] starts=new long[intervalCount];
  // Pack start (high bits) and index (low bits) into one long for sorting.
  for(int intervalIndex=0;intervalIndex<intervalCount;intervalIndex++)starts[intervalIndex]=((long)intervals[intervalIndex][0]<<32)|(intervalIndex&0xffffffffL);
  Arrays.sort(starts);int[] answer=new int[intervalCount];
  for(int intervalIndex=0;intervalIndex<intervalCount;intervalIndex++){
   int low=0,high=intervalCount;
   // Binary search for the smallest start >= end.
   while(low<high){
    int mid=(low+high)>>>1;
    if((starts[mid]>>32)<intervals[intervalIndex][1])low=mid+1;else high=mid;
   }
   answer[intervalIndex]=low==intervalCount?-1:(int)starts[low];
  }
  return answer;
 }
}
