package io.github.xplore.leetcode.p0519;

import java.util.*;
import java.math.*;

// Approach: virtual Fisher-Yates shuffle with a hash map. Pick a random index among the remaining cells and swap it with the last one virtually.
// Time: O(1) per flip, Space: O(flips).
public class Solution {
 private final int columns,total;
 private int remaining;
 private final Map<Integer,Integer> moved=new HashMap<>();
 private final java.util.Random random=new java.util.Random();
 public Solution(int rowCount,int columnCount){columns=columnCount;total=rowCount*columnCount;remaining=total;}
 public int[] flip(){
  // Pick a random remaining cell (it may have been remapped earlier).
  int choice=random.nextInt(remaining),value=moved.getOrDefault(choice,choice);
  int last=--remaining;
  int replacement=moved.getOrDefault(last,last);
  moved.remove(last);
  // Move the last remaining cell's value into the chosen slot.
  if(choice!=last)moved.put(choice,replacement);
  return new int[]{value/columns,value%columns};
 }
 public void reset(){remaining=total;moved.clear();}
}
