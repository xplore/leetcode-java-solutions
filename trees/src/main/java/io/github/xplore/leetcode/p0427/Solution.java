package io.github.xplore.leetcode.p0427;

import java.util.*;
import java.math.*;

public class Solution {
 public Node construct(int[][] grid){return build(grid,0,0,grid.length);}
 private Node build(int[][] grid,int row,int col,int size){
  int value=grid[row][col];boolean uniform=true;
  for(int r=row;r<row+size && uniform;r++)
   for(int c=col;c<col+size;c++)
    if(grid[r][c]!=value){uniform=false;break;}
  Node node=new Node(value==1,uniform);
  if(!uniform){
   int half=size/2;
   node.topLeft=build(grid,row,col,half);
   node.topRight=build(grid,row,col+half,half);
   node.bottomLeft=build(grid,row+half,col,half);
   node.bottomRight=build(grid,row+half,col+half,half);
  }
  return node;
 }
}
