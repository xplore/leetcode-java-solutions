package io.github.xplore.leetcode.p0419;

import java.util.*;
import java.math.*;

// Approach: count only the top-left cell of each ship: an 'X' with no 'X' above and no 'X' to the left.
// Time: O(m*n), Space: O(1).
public class Solution {
 public int countBattleships(char[][] board) {
  int count=0;
  for(int rowIndex=0;rowIndex<board.length;rowIndex++)
   for(int columnIndex=0;columnIndex<board[0].length;columnIndex++)
    if(board[rowIndex][columnIndex]=='X' && (rowIndex==0 || board[rowIndex-1][columnIndex]!='X') && (columnIndex==0 || board[rowIndex][columnIndex-1]!='X'))count++;
  return count;
 }
}
