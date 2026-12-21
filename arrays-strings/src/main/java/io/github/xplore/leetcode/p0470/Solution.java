package io.github.xplore.leetcode.p0470;

import java.util.*;
import java.math.*;

// Approach: rejection sampling. Two rand7() calls give a uniform number 1-49; use 1-40 directly, and reuse the rejected values (41-49, then 1-63, then 1-21) to waste fewer calls.
// Time: O(1) expected, Space: O(1).
public class Solution extends SolBase {
 public int rand10() {
  while(true){
   int value=(rand7()-1)*7+rand7();
   // 1-40 maps evenly onto 1-10.
   if(value<=40)return (value-1)%10+1;
   // Reuse the leftover 41-49 as a new random source (1-9) combined with another rand7().
   value=(value-41)*7+rand7();
   if(value<=60)return (value-1)%10+1;
   // Reuse the leftover 61-63 as a new source (1-3) combined with another rand7().
   value=(value-61)*7+rand7();
   if(value<=20)return (value-1)%10+1;
  }
 }
}
