package io.github.xplore.leetcode.p0629;

import java.util.*;
import java.math.*;

public class Solution{public int kInversePairs(int n,int k){int M=1000000007;int[] a=new int[k+1],b=new int[k+1];a[0]=1;for(int i=2;i<=n;i++){b[0]=1;for(int j=1;j<=k;j++){int v=b[j-1]+a[j];if(v>=M)v-=M;if(j>=i){v-=a[j-i];if(v<0)v+=M;}b[j]=v;}int[] t=a;a=b;b=t;}return a[k];}}
