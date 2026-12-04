package io.github.xplore.leetcode.p0371;

import java.util.*;
import java.math.*;

public class Solution {
 public int getSum(int a,int b) {
  while(b!=0){int carry=(a&b)<<1;a^=b;b=carry;}
  return a;
 }
}
