package io.github.xplore.leetcode.p0421;

import java.util.*;
import java.math.*;

public class Solution {
 public int findMaximumXOR(int[] nums) {
  int capacity=1;while(capacity<nums.length*2)capacity<<=1;
  int[] table=new int[capacity];
  int mask=capacity-1,best=0;
  for(int bit=30;bit>=0;bit--){
   Arrays.fill(table,-1);
   int candidate=(best<<1)|1;
   boolean possible=false;
   for(int value:nums){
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
 private int hash(int x){
  x^=x>>>16;x*=0x7feb352d;x^=x>>>15;x*=0x846ca68b;return x^(x>>>16);
 }
}
