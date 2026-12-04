package io.github.xplore.leetcode.p0480;

import java.util.*;
import java.math.*;

import java.util.*; class Solution { int kth(int[] bit,int m,int lg,int t){ int p=0; for(int b=lg;b>0;b>>=1){int q=p+b;if(q<=m&&bit[q]<t){p=q;t-=bit[q];}} return p+1; } public double[] medianSlidingWindow(int[] a,int k){ int n=a.length; int[] s=a.clone(); Arrays.sort(s); int m=0; for(int i=0;i<n;i++)if(i==0||s[i]!=s[i-1])s[m++]=s[i]; int[] r=new int[n]; for(int i=0;i<n;i++)r[i]=Arrays.binarySearch(s,0,m,a[i])+1; int[] bit=new int[m+1]; int lg=Integer.highestOneBit(m); double[] res=new double[n-k+1]; for(int i=0;i<n;i++){ for(int x=r[i];x<=m;x+=x&-x)bit[x]++; if(i>=k)for(int x=r[i-k];x<=m;x+=x&-x)bit[x]--; if(i>=k-1){ if((k&1)==1)res[i-k+1]=s[kth(bit,m,lg,(k+1)/2)-1]; else res[i-k+1]=((long)s[kth(bit,m,lg,k/2)-1]+s[kth(bit,m,lg,k/2+1)-1])/2.0; } } return res; } }
