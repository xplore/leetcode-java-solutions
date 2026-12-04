package io.github.xplore.leetcode.p0650;

import java.util.*;
import java.math.*;

public class Solution {
 public int minSteps(int n) {
  int steps=0;
  for(int factor=2;factor*factor<=n;factor++)
   while(n%factor==0){steps+=factor;n/=factor;}
  return steps+(n>1?n:0);
 }
}
