package io.github.xplore.leetcode.p0537;

import java.util.*;
import java.math.*;

public class Solution {
 public String complexNumberMultiply(String num1,String num2) {
  int p=num1.indexOf('+'),q=num2.indexOf('+');
  int a=parse(num1,0,p),b=parse(num1,p+1,num1.length()-1);
  int c=parse(num2,0,q),d=parse(num2,q+1,num2.length()-1);
  return (a*c-b*d)+"+"+(a*d+b*c)+"i";
 }
 private int parse(String s,int start,int end){
  int sign=1,value=0;
  if(s.charAt(start)=='-'){sign=-1;start++;}
  while(start<end)value=value*10+s.charAt(start++)-'0';
  return sign*value;
 }
}
