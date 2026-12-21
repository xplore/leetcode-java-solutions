package io.github.xplore.leetcode.p0556;

import java.util.*;
import java.math.*;

// Approach: next permutation of the digits. Find the rightmost digit that can be increased, swap it with the next larger digit on the right, then reverse the suffix.
// Time: O(d), Space: O(d).
public class Solution {
 public int nextGreaterElement(int number) {
  char[] digits=Integer.toString(number).toCharArray();
  // Rightmost digit that is smaller than its successor.
  int pivot=digits.length-2;
  while(pivot>=0 && digits[pivot]>=digits[pivot+1])pivot--;
  if(pivot<0)return -1;
  // Smallest digit on the right that is larger than the pivot.
  int next=digits.length-1;
  while(digits[next]<=digits[pivot])next--;
  char temp=digits[pivot];digits[pivot]=digits[next];digits[next]=temp;
  // Reverse the suffix to make it the smallest arrangement.
  for(int leftIndex=pivot+1,rightIndex=digits.length-1;leftIndex<rightIndex;leftIndex++,rightIndex--){
   temp=digits[leftIndex];digits[leftIndex]=digits[rightIndex];digits[rightIndex]=temp;
  }
  long value=0;for(char digit:digits)value=value*10+digit-'0';
  return value>Integer.MAX_VALUE?-1:(int)value;
 }
}
