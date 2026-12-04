package io.github.xplore.leetcode.p0388;

import java.util.*;
import java.math.*;

public class Solution {
 public int lengthLongestPath(String input) {
  int[] lengths=new int[16];
  int i=0,best=0,n=input.length();
  while(i<n){
   int depth=0;
   while(i<n && input.charAt(i)=='\t'){depth++;i++;}
   int start=i;boolean file=false;
   while(i<n && input.charAt(i)!='\n'){if(input.charAt(i)=='.')file=true;i++;}
   if(depth+1>=lengths.length)lengths=Arrays.copyOf(lengths,Math.max(lengths.length*2,depth+2));
   int total=lengths[depth]+i-start;
   if(file)best=Math.max(best,total);
   else lengths[depth+1]=total+1;
   i++;
  }
  return best;
 }
}
