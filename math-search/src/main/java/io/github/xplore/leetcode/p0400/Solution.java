package io.github.xplore.leetcode.p0400;

import java.util.*;
import java.math.*;

public class Solution {
 public int findNthDigit(int n) {
  long remaining=n,start=1,count=9;
  int digits=1;
  while(remaining>count*digits){
   remaining-=count*digits;count*=10;start*=10;digits++;
  }
  long number=start+(remaining-1)/digits;
  int shifts=digits-1-(int)((remaining-1)%digits);
  while(shifts-->0)number/=10;
  return (int)(number%10);
 }
}
