package io.github.xplore.leetcode.p0567;

import java.util.*;
import java.math.*;

// Approach: fixed-size sliding window with a needed-count array; when 'missing' reaches 0 the window is a permutation.
// Time: O(n), Space: O(1).
public class Solution {
 public boolean checkInclusion(String firstText,String secondText) {
  if(firstText.length()>secondText.length())return false;
  int[] needed=new int[26];
  for(int charIndex=0;charIndex<firstText.length();charIndex++)needed[firstText.charAt(charIndex)-'a']++;
  int missing=firstText.length();
  for(int charIndex=0;charIndex<secondText.length();charIndex++){
   // Add the right character to the window.
   if(needed[secondText.charAt(charIndex)-'a']-->0)missing--;
   // Remove the character leaving the window.
   if(charIndex>=firstText.length() && ++needed[secondText.charAt(charIndex-firstText.length())-'a']>0)missing++;
   if(missing==0)return true;
  }
  return false;
 }
}
