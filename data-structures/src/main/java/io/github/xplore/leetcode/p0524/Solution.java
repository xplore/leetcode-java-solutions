package io.github.xplore.leetcode.p0524;

import java.util.*;
import java.math.*;

public class Solution {
 public String findLongestWord(String s,List<String> dictionary) {
  String best="";
  for(String word:dictionary){
   if(word.length()<best.length() || word.length()>s.length()
    || (word.length()==best.length() && word.compareTo(best)>=0))continue;
   int matched=0;
   for(int i=0;i<s.length() && matched<word.length();i++)
    if(s.charAt(i)==word.charAt(matched))matched++;
   if(matched==word.length())best=word;
  }
  return best;
 }
}
