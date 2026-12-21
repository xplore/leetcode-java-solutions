package io.github.xplore.leetcode.p0343;

import java.util.*;
import java.math.*;

// Approach: math. Break the number into as many 3s as possible (use 2s/4 for the remainder).
// Time: O(n), Space: O(1).
public class Solution {
 public int integerBreak(int number) {
  // Small cases must be split at least once.
  if(number<=3) return number-1;
  int product=1;
  // Take factors of 3 while more than 4 remains; the final remainder (2, 3 or 4) is multiplied in.
  while(number>4){ product*=3; number-=3; }
  return product*number;
 }
}
