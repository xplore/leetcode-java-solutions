package io.github.xplore.leetcode.p0402;

import java.util.*;
import java.math.*;

public class Solution {
 public String removeKdigits(String num,int k) {
  if(k==num.length())return "0";
  char[] stack=new char[num.length()];int size=0;
  for(int i=0;i<num.length();i++){
   char c=num.charAt(i);
   while(size>0 && k>0 && stack[size-1]>c){size--;k--;}
   stack[size++]=c;
  }
  size-=k;
  int start=0;while(start<size && stack[start]=='0')start++;
  return start==size?"0":new String(stack,start,size-start);
 }
}
