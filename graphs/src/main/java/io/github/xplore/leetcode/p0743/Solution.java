package io.github.xplore.leetcode.p0743;

import java.util.*;
import java.math.*;

// Approach: Dijkstra's algorithm with an adjacency list stored in arrays and an O(V^2) selection of the next closest node.
// Time: O(V^2 + E), Space: O(V + E).
public class Solution {
 public int networkDelayTime(int[][] times,int nodeCount,int source) {
  int[] head=new int[nodeCount+1],next=new int[times.length],distance=new int[nodeCount+1];
  Arrays.fill(head,-1);Arrays.fill(distance,Integer.MAX_VALUE);
  // Build the adjacency list (head/next).
  for(int timeIndex=0;timeIndex<times.length;timeIndex++){next[timeIndex]=head[times[timeIndex][0]];head[times[timeIndex][0]]=timeIndex;}
  boolean[] done=new boolean[nodeCount+1];distance[source]=0;int answer=0;
  for(int step=0;step<nodeCount;step++){
   int node=-1;
   // Pick the closest unfinished node.
   for(int index=1;index<=nodeCount;index++)
    if(!done[index] && (node==-1 || distance[index]<distance[node]))node=index;
   if(distance[node]==Integer.MAX_VALUE)return -1;
   done[node]=true;answer=distance[node];
   // Relax outgoing edges.
   for(int edge=head[node];edge!=-1;edge=next[edge]){
    int target=times[edge][1];
    distance[target]=Math.min(distance[target],distance[node]+times[edge][2]);
   }
  }
  return answer;
 }
}
