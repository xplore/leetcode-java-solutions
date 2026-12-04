package io.github.xplore.leetcode.p0433;

import java.util.*;
import java.math.*;

public class Solution {
 public int minMutation(String startGene,String endGene,String[] bank) {
  if(startGene.equals(endGene))return 0;
  int n=bank.length,target=-1;
  for(int i=0;i<n;i++)if(bank[i].equals(endGene))target=i;
  if(target<0)return -1;
  int[] queue=new int[n+1],distance=new int[n];
  Arrays.fill(distance,-1);
  int head=0,tail=1;queue[0]=-1;
  while(head<tail){
   int index=queue[head++];
   String current=index<0?startGene:bank[index];
   int nextDistance=index<0?1:distance[index]+1;
   for(int i=0;i<n;i++){
    if(distance[i]>=0)continue;
    int differences=0;
    for(int j=0;j<8 && differences<=1;j++)if(current.charAt(j)!=bank[i].charAt(j))differences++;
    if(differences!=1)continue;
    if(i==target)return nextDistance;
    distance[i]=nextDistance;queue[tail++]=i;
   }
  }
  return -1;
 }
}
