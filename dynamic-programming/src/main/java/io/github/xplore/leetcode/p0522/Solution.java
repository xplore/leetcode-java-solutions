package io.github.xplore.leetcode.p0522;

import java.util.*;
import java.math.*;

// Approach: a string is an uncommon subsequence if it is not a subsequence of any other string; check each string against all others of at least its length.
// Time: O(n^2 * L), Space: O(1).
public class Solution {
 public int findLUSlength(String[] strs) {
  int best=-1;
  for(int strIndex=0;strIndex<strs.length;strIndex++){
   // Skip strings that cannot beat the best answer.
   if(strs[strIndex].length()<=best)continue;
   boolean unique=true;
   for(int innerIndex=0;innerIndex<strs.length;innerIndex++){
    if(strIndex==innerIndex || strs[innerIndex].length()<strs[strIndex].length())continue;
    // Two-pointer subsequence check of this string against the other one.
    int matched=0;
    for(int position=0;position<strs[innerIndex].length() && matched<strs[strIndex].length();position++)
     if(strs[strIndex].charAt(matched)==strs[innerIndex].charAt(position))matched++;
    if(matched==strs[strIndex].length()){unique=false;break;}
   }
   if(unique)best=strs[strIndex].length();
  }
  return best;
 }
}
