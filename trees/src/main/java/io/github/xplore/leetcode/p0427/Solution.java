package io.github.xplore.leetcode.p0427;

import java.util.*;
import java.math.*;

// Approach: recursively check if the square region has a single value; if yes make a leaf, otherwise split into four quadrants.
// Time: O(n^2 log n), Space: O(log n).
public class Solution {
 public Node construct(int[][] grid){return build(grid,0,0,grid.length);}
 private Node build(int[][] grid,int row,int col,int size){
  int value=grid[row][col];boolean uniform=true;
  // Check whether all cells in the region are equal.
  for(int rowIndex=row;rowIndex<row+size && uniform;rowIndex++)
   for(int columnIndex=col;columnIndex<col+size;columnIndex++)
    if(grid[rowIndex][columnIndex]!=value){uniform=false;break;}
  Node node=new Node(value==1,uniform);
  // Mixed values: build four children.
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
