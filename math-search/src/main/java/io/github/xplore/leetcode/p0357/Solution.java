package io.github.xplore.leetcode.p0357;

import java.util.*;
import java.math.*;

// Approach: combinatorics. Numbers with k distinct digits: 9 * 9 * 8 * ... ; sum up for k = 1..n (n limited to 10).
// Time: O(n), Space: O(1).
public class Solution {
 public int countNumbersWithUniqueDigits(int digitCount) {
  if(digitCount==0)return 1;
  // total starts with 1-digit numbers (and 0).
  int total=10,ways=9;
  for(int digits=2;digits<=digitCount && digits<=10;digits++){
   // Each extra digit has one fewer unused choice.
   ways*=11-digits;total+=ways;
  }
  return total;
 }
}
