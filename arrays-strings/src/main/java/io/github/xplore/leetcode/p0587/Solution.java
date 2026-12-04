package io.github.xplore.leetcode.p0587;

import java.util.*;
import java.math.*;

import java.util.*;class Solution{public int[][] outerTrees(int[][] t){int n=t.length;if(n<=3)return t;Arrays.sort(t,(a,b)->a[0]!=b[0]?a[0]-b[0]:a[1]-b[1]);int[] st=new int[n];boolean[] in=new boolean[n];int cnt=0;for(int pass=0;pass<2;pass++){int k=0;for(int q=0;q<n;q++){int i=pass==0?q:n-1-q;while(k>=2){int[] o=t[st[k-2]],a=t[st[k-1]],b=t[i];if((a[0]-o[0])*(b[1]-o[1])-(a[1]-o[1])*(b[0]-o[0])<0)k--;else break;}st[k++]=i;}for(int j=0;j<k;j++){if(!in[st[j]]){in[st[j]]=true;cnt++;}}}int[][] r=new int[cnt][];int p=0;for(int i=0;i<n;i++)if(in[i])r[p++]=t[i];return r;}}
