package io.github.xplore.leetcode.p0524;

import java.util.*;
import java.math.*;

// Approach: for each dictionary word check if it is a subsequence of the text; keep the longest, ties broken by smaller lexicographic order.
// Time: O(d * n), Space: O(1).
public class Solution {
 public String findLongestWord(String text,List<String> dictionary) {
  String best="";
  for(String word:dictionary){
   // Skip words that cannot improve on the best.
   if(word.length()<best.length() || word.length()>text.length()
    || (word.length()==best.length() && word.compareTo(best)>=0))continue;
   // Two-pointer subsequence check.
   int matched=0;
   for(int index=0;index<text.length() && matched<word.length();index++)
    if(text.charAt(index)==word.charAt(matched))matched++;
   if(matched==word.length())best=word;
  }
  return best;
 }
}
