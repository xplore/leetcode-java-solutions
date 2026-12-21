package io.github.xplore.leetcode.p0438;

import java.util.*;
import java.math.*;

// Approach: fixed-size sliding window over the text with a needed-count array; 'missing' hits 0 when the window is an anagram.
// Time: O(n), Space: O(1).
public class Solution {
 public List<Integer> findAnagrams(String text,String pattern) {
  List<Integer> result=new ArrayList<>();
  if(pattern.length()>text.length())return result;
  int[] needed=new int[26];
  for(int charIndex=0;charIndex<pattern.length();charIndex++)needed[pattern.charAt(charIndex)-'a']++;
  int missing=pattern.length();
  for(int right=0;right<text.length();right++){
   // Add the right character.
   if(needed[text.charAt(right)-'a']-->0)missing--;
   // Remove the character leaving the window.
   if(right>=pattern.length() && ++needed[text.charAt(right-pattern.length())-'a']>0)missing++;
   if(missing==0)result.add(right-pattern.length()+1);
  }
  return result;
 }
}
