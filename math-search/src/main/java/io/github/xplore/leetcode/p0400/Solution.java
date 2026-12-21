package io.github.xplore.leetcode.p0400;

import java.util.*;
import java.math.*;

// Approach: skip whole blocks of numbers with the same digit count (9 one-digit, 90 two-digit, ...),
// then find the exact number and the digit inside it.
// Time: O(log n), Space: O(1).
public class Solution {
 public int findNthDigit(int position) {
  long remaining=position,start=1,count=9;
  int digits=1;
  // Skip blocks of numbers having 'digits' digits.
  while(remaining>count*digits){
   remaining-=count*digits;count*=10;start*=10;digits++;
  }
  // The number containing the digit, and the position of the digit inside it.
  long number=start+(remaining-1)/digits;
  int shifts=digits-1-(int)((remaining-1)%digits);
  while(shifts-->0)number/=10;
  return (int)(number%10);
 }
}
