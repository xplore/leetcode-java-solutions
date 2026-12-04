package io.github.xplore.leetcode.p0567;

import java.util.*;
import java.math.*;

public class Solution {
 public boolean checkInclusion(String s1,String s2) {
  if(s1.length()>s2.length())return false;
  int[] needed=new int[26];
  for(int i=0;i<s1.length();i++)needed[s1.charAt(i)-'a']++;
  int missing=s1.length();
  for(int i=0;i<s2.length();i++){
   if(needed[s2.charAt(i)-'a']-->0)missing--;
   if(i>=s1.length() && ++needed[s2.charAt(i-s1.length())-'a']>0)missing++;
   if(missing==0)return true;
  }
  return false;
 }
}
