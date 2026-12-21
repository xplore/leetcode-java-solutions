package io.github.xplore.leetcode.p0481;

import java.util.*;
import java.math.*;

// Approach: generate the magical string using a bitset, reading each digit as the length of the next group (alternating 1s and 2s) and counting 1s.
// Time: O(n), Space: O(n / 32).
public class Solution {
 public int magicalString(int length) {
  if(length<=3)return 1;
  int[] twos=new int[(length+31)>>>5];twos[0]=6;
  int read=2,write=3,value=1,ones=1;
  while(write<length){
   // The next group's length is the digit at position 'read' (1 or 2).
   int count=1+((twos[read>>>5]>>>(read&31))&1);read++;
   for(int innerIndex=0;innerIndex<count && write<length;innerIndex++,write++){
    if(value==1)ones++;
    else twos[write>>>5]|=1<<(write&31);
   }
   // Alternate between writing 1s and 2s.
   value=3-value;
  }
  return ones;
 }
}
