package io.github.xplore.leetcode.p0695;

import java.util.*;
import java.math.*;

// Approach: scan the grid; start an iterative DFS (explicit stack) at every land cell, sinking cells as they are visited, and measure the island's area.
// Time: O(m*n), Space: O(m*n).
public class Solution {
 public int maxAreaOfIsland(int[][] grid) {
  int rowCount=grid.length,columnCount=grid[0].length,best=0;
  int[] stack=new int[rowCount*columnCount],rowOffsets={-1,1,0,0},columnOffsets={0,0,-1,1};
  for(int rowIndex=0;rowIndex<rowCount;rowIndex++)for(int columnIndex=0;columnIndex<columnCount;columnIndex++){
   if(grid[rowIndex][columnIndex]==0)continue;
   // Start a new island: mark it visited.
   int size=1,area=0;stack[0]=rowIndex*columnCount+columnIndex;grid[rowIndex][columnIndex]=0;
   while(size>0){
    int identifier=stack[--size],row=identifier/columnCount,col=identifier%columnCount;area++;
    for(int direction=0;direction<4;direction++){
     int nextRow=row+rowOffsets[direction],nextColumn=col+columnOffsets[direction];
     // Visit unvisited land neighbours.
     if(nextRow>=0 && nextRow<rowCount && nextColumn>=0 && nextColumn<columnCount && grid[nextRow][nextColumn]==1){
      grid[nextRow][nextColumn]=0;stack[size++]=nextRow*columnCount+nextColumn;
     }
    }
   }
   best=Math.max(best,area);
  }
  return best;
 }
}
