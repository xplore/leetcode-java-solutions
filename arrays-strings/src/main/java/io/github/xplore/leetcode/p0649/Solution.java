package io.github.xplore.leetcode.p0649;

import java.util.*;
import java.math.*;

public class Solution {
 public String predictPartyVictory(String senate) {
  int n=senate.length(),rCount=0;
  for(int i=0;i<n;i++)if(senate.charAt(i)=='R')rCount++;
  if(rCount==0)return "Dire";
  if(rCount==n)return "Radiant";
  int[] radiant=new int[n],dire=new int[n];
  int rh=0,rt=0,dh=0,dt=0;
  for(int i=0;i<n;i++)if(senate.charAt(i)=='R')radiant[rt++]=i;else dire[dt++]=i;
  while(rh<rt && dh<dt){
   int r=radiant[rh++],d=dire[dh++];
   if(r<d)radiant[rt++]=r+n;else dire[dt++]=d+n;
  }
  return rh<rt?"Radiant":"Dire";
 }
}
