package io.github.xplore.leetcode.p0519;

import java.util.*;
import java.math.*;

public class Solution {
 private final int columns,total;
 private int remaining;
 private final Map<Integer,Integer> moved=new HashMap<>();
 private final java.util.Random random=new java.util.Random();
 public Solution(int m,int n){columns=n;total=m*n;remaining=total;}
 public int[] flip(){
  int choice=random.nextInt(remaining),value=moved.getOrDefault(choice,choice);
  int last=--remaining;
  int replacement=moved.getOrDefault(last,last);
  moved.remove(last);
  if(choice!=last)moved.put(choice,replacement);
  return new int[]{value/columns,value%columns};
 }
 public void reset(){remaining=total;moved.clear();}
}
