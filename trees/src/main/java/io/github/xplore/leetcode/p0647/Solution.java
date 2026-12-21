package io.github.xplore.leetcode.p0647;

import java.util.*;
import java.math.*;

// Approach: Manacher's algorithm, counting odd-length palindromes in the first pass and even-length ones in the second.
// Time: O(n), Space: O(n).
public class Solution {
 public int countSubstrings(String text) {
  int textLength=text.length(),total=0,left=0,right=-1;
  int[] radius=new int[textLength];
  for(int textIndex=0;textIndex<textLength;textIndex++){
   // Odd-length palindromes: reuse the mirror position's radius when inside the current window.
   int length=textIndex>right?1:Math.min(radius[left+right-textIndex],right-textIndex+1);
   // Expand around the center.
   while(textIndex-length>=0 && textIndex+length<textLength && text.charAt(textIndex-length)==text.charAt(textIndex+length))length++;
   radius[textIndex]=length;total+=length;
   if(textIndex+length-1>right){left=textIndex-length+1;right=textIndex+length-1;}
  }
  // Second pass: even-length palindromes centered between characters.
  left=0;right=-1;
  for(int textIndex=0;textIndex<textLength;textIndex++){
   int length=textIndex>right?0:Math.min(radius[left+right-textIndex+1],right-textIndex+1);
   while(textIndex-length-1>=0 && textIndex+length<textLength && text.charAt(textIndex-length-1)==text.charAt(textIndex+length))length++;
   radius[textIndex]=length;total+=length;
   if(textIndex+length-1>right){left=textIndex-length;right=textIndex+length-1;}
  }
  return total;
 }
}
