package io.github.xplore.leetcode.p0443;

import java.util.*;
import java.math.*;

// Approach: two pointers. Read a run of equal characters, write the character, then write the digits of the run length (reversed in place).
// Time: O(n), Space: O(1).
public class Solution {
 public int compress(char[] chars) {
  int read=0,write=0;
  while(read<chars.length){
   char character=chars[read];int start=read;
   // Find the end of the current run.
   while(read<chars.length && chars[read]==character)read++;
   chars[write++]=character;int count=read-start;
   if(count>1){
    int digitStart=write;
    // Write the count's digits (in reverse), then reverse them.
    while(count>0){chars[write++]=(char)('0'+count%10);count/=10;}
    for(int leftIndex=digitStart,rightIndex=write-1;leftIndex<rightIndex;leftIndex++,rightIndex--){
     char temp=chars[leftIndex];chars[leftIndex]=chars[rightIndex];chars[rightIndex]=temp;
    }
   }
  }
  return write;
 }
}
