package io.github.xplore.leetcode.p0624;

import java.util.*;
import java.math.*;

// Approach: keep the global min and max of earlier arrays; the best distance for the current array is against those.
// Time: O(m), Space: O(1).
public class Solution {
 public int maxDistance(List<List<Integer>> arrays) {
  List<Integer> first=arrays.get(0);
  int min=first.get(0),max=first.get(first.size()-1),best=0;
  for(int arrayIndex=1;arrayIndex<arrays.size();arrayIndex++){
   List<Integer> row=arrays.get(arrayIndex);
   int low=row.get(0),high=row.get(row.size()-1);
   // Compare this array's extremes with the earlier arrays' extremes.
   best=Math.max(best,Math.max(high-min,max-low));
   min=Math.min(min,low);max=Math.max(max,high);
  }
  return best;
 }
}
