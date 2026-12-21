package io.github.xplore.leetcode.p0388;

import java.util.*;
import java.math.*;

// Approach: parse the listing line by line, keeping lengths[d] = length of the path (with '/') down to depth d.
// Only file lines (containing '.') update the answer.
// Time: O(n), Space: O(depth).
public class Solution {
 public int lengthLongestPath(String input) {
  int[] lengths=new int[16];
  int index=0,best=0,inputLength=input.length();
  while(index<inputLength){
   int depth=0;
   // Depth = number of leading tabs.
   while(index<inputLength && input.charAt(index)=='\t'){depth++;index++;}
   int start=index;boolean file=false;
   while(index<inputLength && input.charAt(index)!='\n'){if(input.charAt(index)=='.')file=true;index++;}
   // Grow the array when the nesting gets deeper.
   if(depth+1>=lengths.length)lengths=Arrays.copyOf(lengths,Math.max(lengths.length*2,depth+2));
   int total=lengths[depth]+index-start;
   // Files update the answer; directories extend the path for the next level.
   if(file)best=Math.max(best,total);
   else lengths[depth+1]=total+1;
   index++;
  }
  return best;
 }
}
