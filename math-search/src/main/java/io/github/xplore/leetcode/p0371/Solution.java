package io.github.xplore.leetcode.p0371;

import java.util.*;
import java.math.*;

// Approach: add without '+': XOR gives the sum without carries, AND shifted left gives the carries; repeat until no carry.
// Time: O(1) (at most 32 rounds), Space: O(1).
public class Solution {
 public int getSum(int first,int second) {
  while(second!=0){int carry=(first&second)<<1;first^=second;second=carry;}
  return first;
 }
}
