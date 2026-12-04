package io.github.xplore.leetcode.p0467;

import java.util.*;
import java.math.*;

public class Solution {
 public int findSubstringInWraproundString(String s) {
  int[] longest=new int[26];int run=0,total=0;
  for(int i=0;i<s.length();i++){
   if(i>0 && (s.charAt(i)-s.charAt(i-1)+26)%26==1)run++;
   else run=1;
   int c=s.charAt(i)-'a';
   if(run>longest[c]){total+=run-longest[c];longest[c]=run;}
  }
  return total;
 }
}
