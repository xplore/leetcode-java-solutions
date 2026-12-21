package io.github.xplore.leetcode.p0688;

import java.util.*;
import java.math.*;

// Approach: DP over moves. previous[cell] = probability of staying on the board for the remaining moves; the next step averages the 8 knight moves.
// Time: O(k * n^2), Space: O(n^2).
public class Solution {
 public double knightProbability(int boardSize,int moves,int row,int column) {
  double[] previous=new double[boardSize*boardSize],current=new double[boardSize*boardSize];
  Arrays.fill(previous,1.0);
  // The 8 knight moves.
  int[] rowOffsets={-2,-2,-1,-1,1,1,2,2},columnOffsets={-1,1,-2,2,-2,2,-1,1};
  for(int move=0;move<moves;move++){
   for(int rowIndex=0;rowIndex<boardSize;rowIndex++)for(int columnIndex=0;columnIndex<boardSize;columnIndex++){
    double probability=0;
    for(int direction=0;direction<8;direction++){
     int nextRow=rowIndex+rowOffsets[direction],nextColumn=columnIndex+columnOffsets[direction];
     // A move off the board contributes 0 probability.
     if(nextRow>=0 && nextRow<boardSize && nextColumn>=0 && nextColumn<boardSize)probability+=previous[nextRow*boardSize+nextColumn];
    }
    current[rowIndex*boardSize+columnIndex]=probability/8;
   }
   double[] temp=previous;previous=current;current=temp;
  }
  return previous[row*boardSize+column];
 }
}
