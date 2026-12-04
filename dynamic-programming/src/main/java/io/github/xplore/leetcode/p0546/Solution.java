package io.github.xplore.leetcode.p0546;

import java.util.*;
import java.math.*;

public class Solution{int[] v,c,memo;int R,K;int f(int l,int r,int k){if(l>r)return 0;int id=(l*R+r)*K+k;if(memo[id]!=0)return memo[id];int res=(c[l]+k)*(c[l]+k)+f(l+1,r,0);for(int m=l+1;m<=r;m++){if(v[m]==v[l]){int x=f(l+1,m-1,0)+f(m,r,k+c[l]);if(x>res)res=x;}}return memo[id]=res;}public int removeBoxes(int[] boxes){int n=boxes.length;v=new int[n];c=new int[n];R=0;for(int i=0;i<n;i++){if(R>0&&v[R-1]==boxes[i])c[R-1]++;else{v[R]=boxes[i];c[R]=1;R++;}}K=n+1;memo=new int[R*R*K];return f(0,R-1,0);}}
