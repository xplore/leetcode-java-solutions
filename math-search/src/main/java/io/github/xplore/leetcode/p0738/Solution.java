package io.github.xplore.leetcode.p0738;

import java.util.*;
import java.math.*;

public class Solution {
 public int monotoneIncreasingDigits(int n) {
  for(long place=10;place<=n;place*=10)
   if((n/place)%10>(n/(place/10))%10)n=(int)((n/place)*place-1);
  return n;
 }
}
