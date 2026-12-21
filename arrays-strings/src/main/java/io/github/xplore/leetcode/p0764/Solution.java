package io.github.xplore.leetcode.p0764;

import java.util.*;
import java.math.*;

// Approach: for every cell compute the longest arm in the four directions (min of left/right/up/down runs), using one array reused across passes.
// The best order is the largest minimum.
// Time: O(n^2), Space: O(n^2).
public class Solution {
    public int orderOfLargestPlusSign(int size, int[][] mines) {
        short[] memo = new short[size*size];
        java.util.Arrays.fill(memo,(short)size);
        // Mines have arm length 0.
        for (int[] mine:mines) memo[mine[0]*size+mine[1]]=0;
        for (int otherIndex=0;otherIndex<size;otherIndex++) {
            // Rows: left-to-right run, then right-to-left run (keep the min).
            int count=0,base=otherIndex*size;
            for (int columnIndex=0;columnIndex<size;columnIndex++) {
                count=memo[base+columnIndex]==0?0:count+1;
                memo[base+columnIndex]=(short)count;
            }
            count=0;
            for (int columnIndex=size-1;columnIndex>=0;columnIndex--) {
                count=memo[base+columnIndex]==0?0:count+1;
                memo[base+columnIndex]=(short)Math.min(memo[base+columnIndex],count);
            }
        }
        int best=0;
        // Columns: top-to-bottom, then bottom-to-top, tracking the best minimum.
        for (int otherIndex=0;otherIndex<size;otherIndex++) {
            int count=0;
            for (int rowIndex=0;rowIndex<size;rowIndex++) {
                int index=rowIndex*size+otherIndex;
                count=memo[index]==0?0:count+1;
                memo[index]=(short)Math.min(memo[index],count);
            }
            count=0;
            for (int rowIndex=size-1;rowIndex>=0;rowIndex--) {
                int index=rowIndex*size+otherIndex;
                count=memo[index]==0?0:count+1;
                best=Math.max(best,Math.min(memo[index],count));
            }
        }
        return best;
    }
}
