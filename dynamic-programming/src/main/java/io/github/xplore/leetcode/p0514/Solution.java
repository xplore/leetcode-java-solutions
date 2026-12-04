package io.github.xplore.leetcode.p0514;

import java.util.*;
import java.math.*;

public class Solution{public int findRotateSteps(String ring,String key){int n=ring.length(),m=key.length();int INF=1<<29;int[] dp=new int[n],nd=new int[n];for(int i=1;i<n;i++)dp[i]=INF;for(int t=0;t<m;t++){char c=key.charAt(t);for(int i=0;i<n;i++){if(ring.charAt(i)!=c){nd[i]=INF;continue;}int best=INF;for(int p=0;p<n;p++){if(dp[p]>=INF)continue;int d=i>p?i-p:p-i;if(n-d<d)d=n-d;if(dp[p]+d<best)best=dp[p]+d;}nd[i]=best;}int[] tmp=dp;dp=nd;nd=tmp;}int r=INF;for(int i=0;i<n;i++)if(dp[i]<r)r=dp[i];return r+m;}}
