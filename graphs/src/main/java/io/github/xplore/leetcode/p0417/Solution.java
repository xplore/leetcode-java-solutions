package io.github.xplore.leetcode.p0417;

import java.util.*;
import java.math.*;

// Approach: multi-source BFS from each ocean's border cells moving to equal-or-higher neighbours.
// Bit 1 = reaches Pacific, bit 2 = reaches Atlantic; cells with both bits (3) are answers.
// Time: O(m*n), Space: O(m*n).
public class Solution {
 public List<List<Integer>> pacificAtlantic(int[][] heights) {
  int heightCount=heights.length,columnCount=heights[0].length;
  byte[] seen=new byte[heightCount*columnCount];int[] queue=new int[heightCount*columnCount];
  // ocean 1 = Pacific (top and left edges), ocean 2 = Atlantic (bottom and right edges).
  for(int ocean=1;ocean<=2;ocean++){
   int tail=0;
   for(int heightIndex=0;heightIndex<heightCount;heightIndex++){
    int identifier=heightIndex*columnCount+(ocean==1?0:columnCount-1);
    if((seen[identifier]&ocean)==0){seen[identifier]|=ocean;queue[tail++]=identifier;}
   }
   for(int columnIndex=0;columnIndex<columnCount;columnIndex++){
    int identifier=(ocean==1?0:heightCount-1)*columnCount+columnIndex;
    if((seen[identifier]&ocean)==0){seen[identifier]|=ocean;queue[tail++]=identifier;}
   }
   int[] rowOffsets={-1,1,0,0},columnOffsets={0,0,-1,1};
   // BFS uphill from the border.
   for(int head=0;head<tail;head++){
    int identifier=queue[head],row=identifier/columnCount,column=identifier%columnCount;
    for(int direction=0;direction<4;direction++){
     int nextRow=row+rowOffsets[direction],nextColumn=column+columnOffsets[direction];
     if(nextRow<0 || nextRow>=heightCount || nextColumn<0 || nextColumn>=columnCount)continue;
     int next=nextRow*columnCount+nextColumn;
     if((seen[next]&ocean)==0 && heights[nextRow][nextColumn]>=heights[row][column]){
      seen[next]|=ocean;queue[tail++]=next;
     }
    }
   }
  }
  List<List<Integer>> result=new ArrayList<>();
  // Cells reachable from both oceans.
  for(int identifier=0;identifier<heightCount*columnCount;identifier++)if(seen[identifier]==3)result.add(Arrays.asList(identifier/columnCount,identifier%columnCount));
  return result;
 }
}
