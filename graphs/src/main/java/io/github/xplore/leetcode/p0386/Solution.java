package io.github.xplore.leetcode.p0386;

import java.util.*;
import java.math.*;

public class Solution {
 public List<Integer> lexicalOrder(int n) {
  List<Integer> result=new ArrayList<>(n);
  int current=1;
  for(int i=0;i<n;i++){
   result.add(current);
   if(current<=n/10)current*=10;
   else{
    while(current%10==9 || current>=n)current/=10;
    current++;
   }
  }
  return result;
 }
}
