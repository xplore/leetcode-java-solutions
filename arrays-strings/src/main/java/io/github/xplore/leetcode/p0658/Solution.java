package io.github.xplore.leetcode.p0658;

import java.util.*;
import java.math.*;

// Approach: binary search for the left edge of a window of k elements; compare distances from x to both ends of the candidate window.
// Time: O(log(n - k) + k), Space: O(1).
public class Solution {
 public List<Integer> findClosestElements(int[] arr,int resultSize,int target) {
  int low=0,high=arr.length-resultSize;
  while(low<high){
   int mid=(low+high)>>>1;
   // If x is farther from arr[mid] than from arr[mid + k], move the window right.
   if((long)target-arr[mid]>(long)arr[mid+resultSize]-target)low=mid+1;else high=mid;
  }
  List<Integer> result=new ArrayList<>(resultSize);
  for(int index=low;index<low+resultSize;index++)result.add(arr[index]);
  return result;
 }
}
