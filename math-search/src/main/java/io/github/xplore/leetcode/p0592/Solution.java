package io.github.xplore.leetcode.p0592;

import java.util.*;
import java.math.*;

// Approach: parse each fraction and add it to the running result using a common denominator, reducing by the gcd each step.
// Time: O(n), Space: O(1).
public class Solution {
 public String fractionAddition(String expression) {
  long numerator=0,denominator=1;int index=0,expressionLength=expression.length();
  while(index<expressionLength){
   // Optional sign before each fraction.
   int sign=1;
   if(expression.charAt(index)=='+' || expression.charAt(index)=='-')
    sign=expression.charAt(index++)=='-'?-1:1;
   long first=0,second=0;
   while(expression.charAt(index)!='/')first=first*10+expression.charAt(index++)-'0';
   index++;
   while(index<expressionLength && expression.charAt(index)>='0' && expression.charAt(index)<='9')
    second=second*10+expression.charAt(index++)-'0';
   // a/b + c/d = (a*d + c*b) / (b*d), then reduce.
   numerator=numerator*second+sign*first*denominator;denominator*=second;
   long divisor=gcd(Math.abs(numerator),denominator);
   numerator/=divisor;denominator/=divisor;
  }
  return numerator+"/"+denominator;
 }
 private long gcd(long first,long second){
  while(second!=0){long remainder=first%second;first=second;second=remainder;}return first;
 }
}
