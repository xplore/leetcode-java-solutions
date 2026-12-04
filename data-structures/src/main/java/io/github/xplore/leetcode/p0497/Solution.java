package io.github.xplore.leetcode.p0497;

import java.util.*;
import java.math.*;

public class Solution {
 private final int[][] rects;
 private final int[] prefix;
 private final java.util.Random random=new java.util.Random();
 public Solution(int[][] rects){
  this.rects=rects;prefix=new int[rects.length+1];
  for(int i=0;i<rects.length;i++)
   prefix[i+1]=prefix[i]+(rects[i][2]-rects[i][0]+1)*(rects[i][3]-rects[i][1]+1);
 }
 public int[] pick(){
  int index=random.nextInt(prefix[rects.length]),lo=0,hi=rects.length;
  while(lo<hi){
   int mid=(lo+hi)>>>1;
   if(prefix[mid+1]<=index)lo=mid+1;else hi=mid;
  }
  int[] rectangle=rects[lo];
  int offset=index-prefix[lo],width=rectangle[2]-rectangle[0]+1;
  return new int[]{rectangle[0]+offset%width,rectangle[1]+offset/width};
 }
}
