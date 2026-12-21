package io.github.xplore.leetcode.p0372;

import java.util.*;
import java.math.*;

// Approach: modular exponentiation. For each digit d of the exponent: result = result^10 * base^d (mod 1337).
// Time: O(n log), Space: O(1).
public class Solution {
 public int superPow(int base,int[] exponentDigits) {
  base%=1337;int result=1;
  for(int digit:exponentDigits)result=pow(result,10)*pow(base,digit)%1337;
  return result;
 }
 // Fast power modulo 1337 (square-and-multiply).
 private int pow(int base,int exponent){
  int result=1;
  while(exponent>0){
   if((exponent&1)!=0)result=result*base%1337;
   base=base*base%1337;exponent>>=1;
  }
  return result;
 }
}
