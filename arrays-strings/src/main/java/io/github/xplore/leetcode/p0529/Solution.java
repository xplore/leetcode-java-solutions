package io.github.xplore.leetcode.p0529;

import java.util.*;
import java.math.*;

// Approach: BFS from the click; reveal a cell with its mine count, and only expand to neighbours when the count is zero.
// Time: O(m*n), Space: O(m*n).
public class Solution {
 public char[][] updateBoard(char[][] board,int[] click) {
  int rowCount=board.length,columnCount=board[0].length;
  // Clicking a mine ends the game.
  if(board[click[0]][click[1]]=='M'){board[click[0]][click[1]]='X';return board;}
  int[] queue=new int[rowCount*columnCount];int head=0,tail=1;
  queue[0]=click[0]*columnCount+click[1];board[click[0]][click[1]]='B';
  while(head<tail){
   int identifier=queue[head++],row=identifier/columnCount,col=identifier%columnCount,mines=0;
   int rowStart=Math.max(0,row-1),rowEnd=Math.min(rowCount-1,row+1);
   int columnStart=Math.max(0,col-1),columnEnd=Math.min(columnCount-1,col+1);
   for(int rowIndex=rowStart;rowIndex<=rowEnd;rowIndex++)for(int columnIndex=columnStart;columnIndex<=columnEnd;columnIndex++)if(board[rowIndex][columnIndex]=='M')mines++;
   // Cell touches mines: show the number and stop expanding.
   if(mines>0){board[row][col]=(char)('0'+mines);continue;}
   // Empty cell: reveal and queue all unrevealed neighbours.
   for(int rowIndex=rowStart;rowIndex<=rowEnd;rowIndex++)for(int columnIndex=columnStart;columnIndex<=columnEnd;columnIndex++)
    if(board[rowIndex][columnIndex]=='E'){board[rowIndex][columnIndex]='B';queue[tail++]=rowIndex*columnCount+columnIndex;}
  }
  return board;
 }
}
