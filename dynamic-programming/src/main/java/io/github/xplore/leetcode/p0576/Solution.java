package io.github.xplore.leetcode.p0576;

import java.util.*;
import java.math.*;

// Approach: DP over moves. Each cell's count = ways from its four neighbours; a missing neighbour (outside the grid) counts as one way out.
// Two arrays are swapped each move.
// Time: O(moves * m * n), Space: O(m * n).
public class Solution {
 public int findPaths(int rows,int columns,int maxMove,int startRow,int startColumn) {
  int[] previous=new int[rows*columns],current=new int[rows*columns];
  final int mod=1000000007;
  for(int move=1;move<=maxMove;move++){
   for(int otherIndex=0;otherIndex<rows;otherIndex++)for(int anotherIndex=0;anotherIndex<columns;anotherIndex++){
    int identifier=otherIndex*columns+anotherIndex;
    // A neighbour outside the grid adds 1 (a path leaving the boundary).
    long count=(otherIndex==0?1:previous[identifier-columns])+(long)(otherIndex==rows-1?1:previous[identifier+columns]);
    count+=(anotherIndex==0?1:previous[identifier-1])+(long)(anotherIndex==columns-1?1:previous[identifier+1]);
    current[identifier]=(int)(count%mod);
   }
   int[] temp=previous;previous=current;current=temp;
  }
  return previous[startRow*columns+startColumn];
 }
}
