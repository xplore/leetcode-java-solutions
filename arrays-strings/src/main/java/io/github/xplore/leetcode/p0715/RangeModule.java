package io.github.xplore.leetcode.p0715;

import java.util.*;
import java.math.*;

import java.util.*;class RangeModule{int[] L=new int[1<<15],R=new int[1<<15];int sz;int f(int[] A,int x){int lo=0,hi=sz;while(lo<hi){int m=(lo+hi)>>>1;if(A[m]>=x)hi=m;else lo=m+1;}return lo;}void rep(int i,int j,int a,int b,int c,int d){int p=a<b?1:0,q=c<d?1:0,t=p+q;System.arraycopy(L,j,L,i+t,sz-j);System.arraycopy(R,j,R,i+t,sz-j);if(p>0){L[i]=a;R[i]=b;}if(q>0){L[i+p]=c;R[i+p]=d;}sz+=t-(j-i);}public RangeModule(){}public void addRange(int left,int right){int i=f(R,left),j=f(L,right+1);if(i<j){left=Math.min(left,L[i]);right=Math.max(right,R[j-1]);}rep(i,j,left,right,0,0);}public boolean queryRange(int left,int right){int i=f(L,left+1)-1;return i>=0&&R[i]>=right;}public void removeRange(int left,int right){int i=f(R,left+1),j=f(L,right);if(i<j)rep(i,j,L[i],left,right,R[j-1]);}}
