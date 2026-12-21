package io.github.xplore.leetcode.p0670;

import java.util.*;
import java.math.*;

// Approach: scan from the right tracking the index of the largest digit; the last (leftmost) digit smaller than a larger digit to its right is swapped with that maximum.
// Time: O(d), Space: O(d).
public class Solution {
 public int maximumSwap(int num) {
  char[] digits=Integer.toString(num).toCharArray();
  int max=digits.length-1,left=-1,right=-1;
  for(int index=digits.length-2;index>=0;index--){
   // New maximum digit (further left is better for ties).
   if(digits[index]>digits[max])max=index;
   // A smaller digit before a larger one: candidate swap.
   else if(digits[index]<digits[max]){left=index;right=max;}
  }
  if(left<0)return num;
  char temp=digits[left];digits[left]=digits[right];digits[right]=temp;
  int result=0;for(char digit:digits)result=result*10+digit-'0';
  return result;
 }
}
