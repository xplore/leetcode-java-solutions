package io.github.xplore.leetcode.p0633;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean judgeSquareSum(int c) {
  long left=0,right=(long)Math.sqrt(c);
  while(left<=right){
   long sum=left*left+right*right;
   if(sum==c)return true;
   if(sum<c)left++;else right--;
  }
  return false;
 }
}
