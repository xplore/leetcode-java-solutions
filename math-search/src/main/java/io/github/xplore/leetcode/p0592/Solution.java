package io.github.xplore.leetcode.p0592;

import java.util.*;
import java.math.*;

public class Solution {
 public String fractionAddition(String expression) {
  long numerator=0,denominator=1;int index=0,n=expression.length();
  while(index<n){
   int sign=1;
   if(expression.charAt(index)=='+' || expression.charAt(index)=='-')
    sign=expression.charAt(index++)=='-'?-1:1;
   long a=0,b=0;
   while(expression.charAt(index)!='/')a=a*10+expression.charAt(index++)-'0';
   index++;
   while(index<n && expression.charAt(index)>='0' && expression.charAt(index)<='9')
    b=b*10+expression.charAt(index++)-'0';
   numerator=numerator*b+sign*a*denominator;denominator*=b;
   long divisor=gcd(Math.abs(numerator),denominator);
   numerator/=divisor;denominator/=divisor;
  }
  return numerator+"/"+denominator;
 }
 private long gcd(long a,long b){
  while(b!=0){long remainder=a%b;a=b;b=remainder;}return a;
 }
}
