package io.github.xplore.leetcode.p0670;

import java.util.*;
import java.math.*;

public class Solution {
 public int maximumSwap(int num) {
  char[] digits=Integer.toString(num).toCharArray();
  int max=digits.length-1,left=-1,right=-1;
  for(int i=digits.length-2;i>=0;i--){
   if(digits[i]>digits[max])max=i;
   else if(digits[i]<digits[max]){left=i;right=max;}
  }
  if(left<0)return num;
  char temp=digits[left];digits[left]=digits[right];digits[right]=temp;
  int result=0;for(char digit:digits)result=result*10+digit-'0';
  return result;
 }
}
