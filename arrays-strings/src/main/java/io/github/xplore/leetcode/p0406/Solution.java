package io.github.xplore.leetcode.p0406;

import java.util.*;
import java.math.*;

// Approach: sort by height ascending (ties: larger k first), then place each person into the k-th remaining empty slot.
// A Fenwick tree finds the k-th free slot in O(log n).
// Time: O(n log n), Space: O(n).
public class Solution {
 public int[][] reconstructQueue(int[][] people) {
  // Shorter first; equal heights with the larger k first.
  Arrays.sort(people,(first,second)->first[0]==second[0]?Integer.compare(second[1],first[1]):Integer.compare(first[0],second[0]));
  int rowCount=people.length;int[] tree=new int[rowCount+1];
  // Fenwick tree initialised with 1 for every free slot.
  for(int rowIndex=1;rowIndex<=rowCount;rowIndex++)tree[rowIndex]=rowIndex&-rowIndex;
  int[][] answer=new int[rowCount][];
  for(int[] person:people){
   int rank=person[1]+1,index=0;
   // Binary descent on the Fenwick tree to find the slot with the given rank.
   for(int bit=Integer.highestOneBit(rowCount);bit!=0;bit>>=1){
    int next=index+bit;
    if(next<=rowCount && tree[next]<rank){index=next;rank-=tree[next];}
   }
   answer[index]=person;
   // Mark the slot as used.
   for(int rowIndex=index+1;rowIndex<=rowCount;rowIndex+=rowIndex&-rowIndex)tree[rowIndex]--;
  }
  return answer;
 }
}
