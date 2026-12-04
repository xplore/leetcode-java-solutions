package io.github.xplore.leetcode.p0699;

import java.util.*;
import java.math.*;

import java.util.*;class Solution{public List<Integer> fallingSquares(int[][] p){int n=p.length,mx=0;int[] h=new int[n];List<Integer> res=new ArrayList<>(n);for(int i=0;i<n;i++){int l=p[i][0],e=l+p[i][1],b=0;for(int j=0;j<i;j++)if(p[j][0]<e&&p[j][0]+p[j][1]>l&&h[j]>b)b=h[j];h[i]=b+p[i][1];if(h[i]>mx)mx=h[i];res.add(mx);}return res;}}
