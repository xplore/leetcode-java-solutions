package io.github.xplore.leetcode.p0466;

import java.util.*;
import java.math.*;

public class Solution { public int getMaxRepetitions(String s1,int n1,String s2,int n2){ char[] a=s1.toCharArray(),b=s2.toCharArray(); int la=a.length,lb=b.length; int[] nx=new int[lb],ct=new int[lb]; for(int j=0;j<lb;j++){int p=j,c=0;for(int i=0;i<la;i++)if(a[i]==b[p]){if(++p==lb){p=0;c++;}}nx[j]=p;ct[j]=c;} long tot=0; int j=0; for(int i=0;i<n1;i++){tot+=ct[j];j=nx[j];} return (int)(tot/n2); } }
