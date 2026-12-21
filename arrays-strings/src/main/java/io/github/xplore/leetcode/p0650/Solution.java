package io.github.xplore.leetcode.p0650;

import java.util.*;
import java.math.*;

// Approach: the answer is the sum of prime factors of n (copy-paste cost to build each factor).
// Time: O(sqrt n), Space: O(1).
public class Solution {
 public int minSteps(int number) {
  int steps=0;
  for(int factor=2;factor*factor<=number;factor++)
   // Divide out each factor, adding it to the steps.
   while(number%factor==0){steps+=factor;number/=factor;}
  return steps+(number>1?number:0);
 }
}
