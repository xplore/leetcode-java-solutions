package io.github.xplore.leetcode.p0421;

import java.util.*;
import java.math.*;

// Approach: build the answer bit by bit from the top; for each bit check (with an open-addressing hash set of prefixes) if some pair
// of prefixes XORs to the candidate answer.
// Time: O(32 * n), Space: O(n).
public class Solution {
 public int findMaximumXOR(int[] nums) {
  int capacity=1;while(capacity<nums.length*2)capacity<<=1;
  int[] table=new int[capacity];
  int mask=capacity-1,best=0;
  // Decide the answer bit by bit from the highest bit.
  for(int bit=30;bit>=0;bit--){
   Arrays.fill(table,-1);
   // Try to set the current bit in the answer.
   int candidate=(best<<1)|1;
   boolean possible=false;
   for(int value:nums){
    // If prefix ^ candidate was seen, two numbers can achieve the candidate.
    int prefix=value>>>bit,wanted=prefix^candidate;
    int slot=hash(wanted)&mask;
    while(table[slot]!=-1 && table[slot]!=wanted)slot=(slot+1)&mask;
    if(table[slot]==wanted){possible=true;break;}
    slot=hash(prefix)&mask;
    while(table[slot]!=-1 && table[slot]!=prefix)slot=(slot+1)&mask;
    table[slot]=prefix;
   }
   best=(best<<1)|(possible?1:0);
  }
  return best;
 }
 // Integer hash mixing function.
 private int hash(int value){
  value^=value>>>16;value*=0x7feb352d;value^=value>>>15;value*=0x846ca68b;return value^(value>>>16);
 }
}
