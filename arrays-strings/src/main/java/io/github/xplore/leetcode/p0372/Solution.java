package io.github.xplore.leetcode.p0372;

import java.util.*;
import java.math.*;

public class Solution {
 public int superPow(int a,int[] b) {
  a%=1337;int result=1;
  for(int digit:b)result=pow(result,10)*pow(a,digit)%1337;
  return result;
 }
 private int pow(int base,int exponent){
  int result=1;
  while(exponent>0){
   if((exponent&1)!=0)result=result*base%1337;
   base=base*base%1337;exponent>>=1;
  }
  return result;
 }
}
