package io.github.xplore.leetcode.p0397;

import java.util.*;
import java.math.*;

// Approach: greedy bit manipulation. Even: halve. Odd: choose +1 or -1 so that the result has more trailing zeros (special case 3 -> 2 -> 1).
// Time: O(log n), Space: O(1).
public class Solution {
 public int integerReplacement(int number) {
  long value=number;int steps=0;
  while(value!=1){
   if((value&1)==0)value>>=1;
   // Odd: subtract if the next bits are 01 (or the number is 3), otherwise add.
   else if(value==3 || (value&3)==1)value--;
   else value++;
   steps++;
  }
  return steps;
 }
}
