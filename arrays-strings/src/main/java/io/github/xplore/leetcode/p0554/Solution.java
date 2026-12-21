package io.github.xplore.leetcode.p0554;

import java.util.*;
import java.math.*;

// Approach: count how often each vertical edge position (excluding the wall's right end) occurs; cut through the most common edge.
// Time: O(total bricks), Space: O(edges).
public class Solution {
 public int leastBricks(List<List<Integer>> wall) {
  Map<Long,Integer> edges=new HashMap<>();int most=0;
  for(List<Integer> row:wall){
   long position=0;int index=0;
   for(int width:row){
    position+=width;
    // The outer edge does not count.
    if(++index==row.size())break;
    int count=edges.getOrDefault(position,0)+1;
    edges.put(position,count);most=Math.max(most,count);
   }
  }
  return wall.size()-most;
 }
}
