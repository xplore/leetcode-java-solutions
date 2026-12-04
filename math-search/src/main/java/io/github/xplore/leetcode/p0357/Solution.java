package io.github.xplore.leetcode.p0357;

import java.util.*;
import java.math.*;

public class Solution {
 public int countNumbersWithUniqueDigits(int n) {
  if(n==0)return 1;
  int total=10,ways=9;
  for(int digits=2;digits<=n && digits<=10;digits++){
   ways*=11-digits;total+=ways;
  }
  return total;
 }
}
