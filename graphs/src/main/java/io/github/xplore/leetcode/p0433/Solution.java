package io.github.xplore.leetcode.p0433;

import java.util.*;
import java.math.*;

// Approach: BFS over bank genes; two genes are adjacent if they differ in exactly one character.
// Time: O(n^2 * 8), Space: O(n).
public class Solution {
 public int minMutation(String startGene,String endGene,String[] bank) {
  if(startGene.equals(endGene))return 0;
  int bankLength=bank.length,target=-1;
  for(int bankIndex=0;bankIndex<bankLength;bankIndex++)if(bank[bankIndex].equals(endGene))target=bankIndex;
  if(target<0)return -1;
  int[] queue=new int[bankLength+1],distance=new int[bankLength];
  Arrays.fill(distance,-1);
  // Index -1 stands for the start gene.
  int head=0,tail=1;queue[0]=-1;
  while(head<tail){
   int index=queue[head++];
   String current=index<0?startGene:bank[index];
   int nextDistance=index<0?1:distance[index]+1;
   for(int bankIndex=0;bankIndex<bankLength;bankIndex++){
    if(distance[bankIndex]>=0)continue;
    // Count differing characters (stop after 2).
    int differences=0;
    for(int innerIndex=0;innerIndex<8 && differences<=1;innerIndex++)if(current.charAt(innerIndex)!=bank[bankIndex].charAt(innerIndex))differences++;
    if(differences!=1)continue;
    // Found the end gene.
    if(bankIndex==target)return nextDistance;
    distance[bankIndex]=nextDistance;queue[tail++]=bankIndex;
   }
  }
  return -1;
 }
}
