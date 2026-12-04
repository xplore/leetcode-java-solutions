package io.github.xplore.leetcode.p0529;

import java.util.*;
import java.math.*;

public class Solution {
 public char[][] updateBoard(char[][] board,int[] click) {
  int m=board.length,n=board[0].length;
  if(board[click[0]][click[1]]=='M'){board[click[0]][click[1]]='X';return board;}
  int[] queue=new int[m*n];int head=0,tail=1;
  queue[0]=click[0]*n+click[1];board[click[0]][click[1]]='B';
  while(head<tail){
   int id=queue[head++],row=id/n,col=id%n,mines=0;
   int r0=Math.max(0,row-1),r1=Math.min(m-1,row+1);
   int c0=Math.max(0,col-1),c1=Math.min(n-1,col+1);
   for(int r=r0;r<=r1;r++)for(int c=c0;c<=c1;c++)if(board[r][c]=='M')mines++;
   if(mines>0){board[row][col]=(char)('0'+mines);continue;}
   for(int r=r0;r<=r1;r++)for(int c=c0;c<=c1;c++)
    if(board[r][c]=='E'){board[r][c]='B';queue[tail++]=r*n+c;}
  }
  return board;
 }
}
