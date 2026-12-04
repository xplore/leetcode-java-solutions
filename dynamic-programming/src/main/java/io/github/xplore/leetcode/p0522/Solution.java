package io.github.xplore.leetcode.p0522;

import java.util.*;
import java.math.*;

public class Solution {
 public int findLUSlength(String[] strs) {
  int best=-1;
  for(int i=0;i<strs.length;i++){
   if(strs[i].length()<=best)continue;
   boolean unique=true;
   for(int j=0;j<strs.length;j++){
    if(i==j || strs[j].length()<strs[i].length())continue;
    int matched=0;
    for(int p=0;p<strs[j].length() && matched<strs[i].length();p++)
     if(strs[i].charAt(matched)==strs[j].charAt(p))matched++;
    if(matched==strs[i].length()){unique=false;break;}
   }
   if(unique)best=strs[i].length();
  }
  return best;
 }
}
