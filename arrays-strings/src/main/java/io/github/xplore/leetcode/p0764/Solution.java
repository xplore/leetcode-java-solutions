package io.github.xplore.leetcode.p0764;

import java.util.*;
import java.math.*;

public class Solution {
    public int orderOfLargestPlusSign(int n, int[][] mines) {
        short[] dp = new short[n*n];
        java.util.Arrays.fill(dp,(short)n);
        for (int[] m:mines) dp[m[0]*n+m[1]]=0;
        for (int r=0;r<n;r++) {
            int count=0,base=r*n;
            for (int c=0;c<n;c++) {
                count=dp[base+c]==0?0:count+1;
                dp[base+c]=(short)count;
            }
            count=0;
            for (int c=n-1;c>=0;c--) {
                count=dp[base+c]==0?0:count+1;
                dp[base+c]=(short)Math.min(dp[base+c],count);
            }
        }
        int best=0;
        for (int c=0;c<n;c++) {
            int count=0;
            for (int r=0;r<n;r++) {
                int i=r*n+c;
                count=dp[i]==0?0:count+1;
                dp[i]=(short)Math.min(dp[i],count);
            }
            count=0;
            for (int r=n-1;r>=0;r--) {
                int i=r*n+c;
                count=dp[i]==0?0:count+1;
                best=Math.max(best,Math.min(dp[i],count));
            }
        }
        return best;
    }
}
