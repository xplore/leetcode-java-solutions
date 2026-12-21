package io.github.xplore.leetcode.p0699;

import java.util.*;
import java.math.*;

// Approach: for each square, find the tallest earlier square it overlaps in x; its height is that plus its side; track the running maximum.
// Note: written in a compact style on one line.
// Time: O(n^2), Space: O(n).
import java.util.*;class Solution{public List<Integer> fallingSquares(int[][] table){int rowCount=table.length,maximum=0;int[] values=new int[rowCount];List<Integer> res=new ArrayList<>(rowCount);for(int rowIndex=0;rowIndex<rowCount;rowIndex++){int left=table[rowIndex][0],element=left+table[rowIndex][1],second=0;for(int innerIndex=0;innerIndex<rowIndex;innerIndex++)if(table[innerIndex][0]<element&&table[innerIndex][0]+table[innerIndex][1]>left&&values[innerIndex]>second)second=values[innerIndex];values[rowIndex]=second+table[rowIndex][1];if(values[rowIndex]>maximum)maximum=values[rowIndex];res.add(maximum);}return res;}}
