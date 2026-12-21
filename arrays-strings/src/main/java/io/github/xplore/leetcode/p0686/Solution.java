package io.github.xplore.leetcode.p0686;

import java.util.*;
import java.math.*;

// Approach: KMP search of B in A repeated enough times (about len(A) + len(B) characters), reading A cyclically.
// The number of repetitions is derived from the end index of the match.
// Time: O(m + n), Space: O(n).
public class Solution {
 public int repeatedStringMatch(String text,String otherText) {
  int textLength=text.length(),otherTextLength=otherText.length();int[] prefix=new int[otherTextLength];
  // Prefix function of B.
  for(int otherTextIndex=1,innerIndex=0;otherTextIndex<otherTextLength;otherTextIndex++){
   while(innerIndex>0 && otherText.charAt(otherTextIndex)!=otherText.charAt(innerIndex))innerIndex=prefix[innerIndex-1];
   if(otherText.charAt(otherTextIndex)==otherText.charAt(innerIndex))innerIndex++;
   prefix[otherTextIndex]=innerIndex;
  }
  // Scan the repeated A (index modulo length) using KMP.
  for(int index=0,innerIndex=0;index<textLength+otherTextLength-1;index++){
   char character=text.charAt(index%textLength);
   while(innerIndex>0 && character!=otherText.charAt(innerIndex))innerIndex=prefix[innerIndex-1];
   if(character==otherText.charAt(innerIndex))innerIndex++;
   if(innerIndex==otherTextLength)return (index+textLength)/textLength;
  }
  return -1;
 }
}
