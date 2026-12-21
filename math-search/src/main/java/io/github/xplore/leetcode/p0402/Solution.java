package io.github.xplore.leetcode.p0402;

import java.util.*;
import java.math.*;

// Approach: greedy monotonic stack; remove a previous larger digit while removals remain.
// Then drop leftover removals from the end and strip leading zeros.
// Time: O(n), Space: O(n).
public class Solution {
 public String removeKdigits(String num,int removals) {
  if(removals==num.length())return "0";
  char[] stack=new char[num.length()];int size=0;
  for(int charIndex=0;charIndex<num.length();charIndex++){
   char character=num.charAt(charIndex);
   // A smaller digit arrives: pop larger digits before it.
   while(size>0 && removals>0 && stack[size-1]>character){size--;removals--;}
   stack[size++]=character;
  }
  // Remove any leftover digits from the end.
  size-=removals;
  // Strip leading zeros.
  int start=0;while(start<size && stack[start]=='0')start++;
  return start==size?"0":new String(stack,start,size-start);
 }
}
