package io.github.xplore.leetcode.p0624;

import java.util.*;
import java.math.*;

public class Solution {
 public int maxDistance(List<List<Integer>> arrays) {
  List<Integer> first=arrays.get(0);
  int min=first.get(0),max=first.get(first.size()-1),best=0;
  for(int i=1;i<arrays.size();i++){
   List<Integer> row=arrays.get(i);
   int low=row.get(0),high=row.get(row.size()-1);
   best=Math.max(best,Math.max(high-min,max-low));
   min=Math.min(min,low);max=Math.max(max,high);
  }
  return best;
 }
}
