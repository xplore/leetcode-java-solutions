package io.github.xplore.leetcode.p0587;

import java.util.*;
import java.math.*;

// Approach: Andrew's monotone chain convex hull (cross product), run forward and backward; collinear points are kept.
// Note: written in a compact style on one line.
// Time: O(n log n), Space: O(n).
import java.util.*;class Solution{public int[][] outerTrees(int[][] table){int rowCount=table.length;if(rowCount<=3)return table;Arrays.sort(table,(first,second)->first[0]!=second[0]?first[0]-second[0]:first[1]-second[1]);int[] hullStack=new int[rowCount];boolean[] inHull=new boolean[rowCount];int cnt=0;for(int pass=0;pass<2;pass++){int count=0;for(int rowIndex=0;rowIndex<rowCount;rowIndex++){int index=pass==0?rowIndex:rowCount-1-rowIndex;while(count>=2){int[] values=table[hullStack[count-2]],firstValues=table[hullStack[count-1]],secondValues=table[index];if((firstValues[0]-values[0])*(secondValues[1]-values[1])-(firstValues[1]-values[1])*(secondValues[0]-values[0])<0)count--;else break;}hullStack[count++]=index;}for(int innerIndex=0;innerIndex<count;innerIndex++){if(!inHull[hullStack[innerIndex]]){inHull[hullStack[innerIndex]]=true;cnt++;}}}int[][] otherTable=new int[cnt][];int position=0;for(int rowIndex=0;rowIndex<rowCount;rowIndex++)if(inHull[rowIndex])otherTable[position++]=table[rowIndex];return otherTable;}}
