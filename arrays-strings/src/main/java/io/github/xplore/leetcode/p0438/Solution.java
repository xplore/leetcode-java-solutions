package io.github.xplore.leetcode.p0438;

import java.util.*;
import java.math.*;

public class Solution {
 public List<Integer> findAnagrams(String s,String p) {
  List<Integer> result=new ArrayList<>();
  if(p.length()>s.length())return result;
  int[] needed=new int[26];
  for(int i=0;i<p.length();i++)needed[p.charAt(i)-'a']++;
  int missing=p.length();
  for(int right=0;right<s.length();right++){
   if(needed[s.charAt(right)-'a']-->0)missing--;
   if(right>=p.length() && ++needed[s.charAt(right-p.length())-'a']>0)missing++;
   if(missing==0)result.add(right-p.length()+1);
  }
  return result;
 }
}
