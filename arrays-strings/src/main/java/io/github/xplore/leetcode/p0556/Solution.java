package io.github.xplore.leetcode.p0556;

import java.util.*;
import java.math.*;

public class Solution {
 public int nextGreaterElement(int n) {
  char[] digits=Integer.toString(n).toCharArray();
  int pivot=digits.length-2;
  while(pivot>=0 && digits[pivot]>=digits[pivot+1])pivot--;
  if(pivot<0)return -1;
  int next=digits.length-1;
  while(digits[next]<=digits[pivot])next--;
  char temp=digits[pivot];digits[pivot]=digits[next];digits[next]=temp;
  for(int l=pivot+1,r=digits.length-1;l<r;l++,r--){
   temp=digits[l];digits[l]=digits[r];digits[r]=temp;
  }
  long value=0;for(char digit:digits)value=value*10+digit-'0';
  return value>Integer.MAX_VALUE?-1:(int)value;
 }
}
