package io.github.xplore.leetcode.p0691;

import java.util.*;
import java.math.*;

import java.util.*;class Solution{public int minStickers(String[] stickers,String target){int n=target.length(),F=1<<n,k=stickers.length;int[][] c=new int[k][26];for(int i=0;i<k;i++)for(char ch:stickers[i].toCharArray())c[i][ch-'a']++;int[] t=new int[n];for(int i=0;i<n;i++)t[i]=target.charAt(i)-'a';int[] dp=new int[F];Arrays.fill(dp,99);dp[0]=0;int[] u=new int[26];for(int m=0;m<F-1;m++){if(dp[m]>=99)continue;int f=Integer.numberOfTrailingZeros(~m);for(int s=0;s<k;s++){if(c[s][t[f]]==0)continue;System.arraycopy(c[s],0,u,0,26);int nm=m;for(int i=0;i<n;i++)if((nm>>i&1)==0&&u[t[i]]>0){u[t[i]]--;nm|=1<<i;}if(dp[nm]>dp[m]+1)dp[nm]=dp[m]+1;}}return dp[F-1]>=99?-1:dp[F-1];}}
