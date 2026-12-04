package io.github.xplore.leetcode.p0710;

import java.util.*;
import java.math.*;

import java.util.*;class Solution{int m;int[] k,v;Random r=new Random();public Solution(int n,int[] b){m=n-b.length;Arrays.sort(b);int c=0;while(c<b.length&&b[c]<m)c++;k=new int[c];v=new int[c];int q=c,x=m;for(int i=0;i<c;i++){k[i]=b[i];while(q<b.length&&b[q]==x){q++;x++;}v[i]=x++;}}public int pick(){int x=r.nextInt(m);int i=Arrays.binarySearch(k,x);return i>=0?v[i]:x;}}
