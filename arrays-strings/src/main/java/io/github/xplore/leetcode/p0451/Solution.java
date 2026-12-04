package io.github.xplore.leetcode.p0451;

import java.util.*;
import java.math.*;

public class Solution {
 public String frequencySort(String s) {
  int[] frequencies=new int[128];
  for(int c=0;c<128;c++)frequencies[c]=c;
  for(int i=0;i<s.length();i++)frequencies[s.charAt(i)]+=128;
  Arrays.sort(frequencies);
  char[] result=new char[s.length()];int position=0;
  for(int i=127;i>=0;i--){
   int entry=frequencies[i],count=entry>>>7;
   Arrays.fill(result,position,position+count,(char)(entry&127));
   position+=count;
  }
  return new String(result);
 }
}
