package io.github.xplore.leetcode.p0649;

import java.util.*;
import java.math.*;

// Approach: two queues of senator positions. The earlier senator bans the other and re-enters the queue for the next round (index + n).
// Time: O(n), Space: O(n).
public class Solution {
 public String predictPartyVictory(String senate) {
  int senateLength=senate.length(),rCount=0;
  for(int senateIndex=0;senateIndex<senateLength;senateIndex++)if(senate.charAt(senateIndex)=='R')rCount++;
  if(rCount==0)return "Dire";
  if(rCount==senateLength)return "Radiant";
  int[] radiant=new int[senateLength],dire=new int[senateLength];
  int radiantHead=0,radiantTail=0,direHead=0,direTail=0;
  for(int senateIndex=0;senateIndex<senateLength;senateIndex++)if(senate.charAt(senateIndex)=='R')radiant[radiantTail++]=senateIndex;else dire[direTail++]=senateIndex;
  // The senator with the smaller index acts first and eliminates the other party's front senator.
  while(radiantHead<radiantTail && direHead<direTail){
   int right=radiant[radiantHead++],distance=dire[direHead++];
   if(right<distance)radiant[radiantTail++]=right+senateLength;else dire[direTail++]=distance+senateLength;
  }
  return radiantHead<radiantTail?"Radiant":"Dire";
 }
}
