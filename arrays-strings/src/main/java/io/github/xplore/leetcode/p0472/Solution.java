package io.github.xplore.leetcode.p0472;

import java.util.*;
import java.math.*;

import java.util.*; class Solution { public List<String> findAllConcatenatedWordsInADict(String[] words){ int tot=1,ml=0; for(String w:words){tot+=w.length();ml=Math.max(ml,w.length());} int[] tr=new int[tot*26]; boolean[] en=new boolean[tot]; int nc=1; for(String w:words){ int x=0; for(int i=0;i<w.length();i++){int c=w.charAt(i)-'a';int y=tr[x*26+c];if(y==0){y=nc++;tr[x*26+c]=y;}x=y;} en[x]=true; } List<String> r=new ArrayList<>(); boolean[] dp=new boolean[ml+2]; for(String w:words){ int L=w.length(); if(L<2)continue; Arrays.fill(dp,0,L+1,false); dp[0]=true; for(int i=0;i<L&&!dp[L];i++){ if(!dp[i])continue; int x=0; for(int j=i;j<L;j++){ x=tr[x*26+w.charAt(j)-'a']; if(x==0)break; if(en[x]&&(i>0||j<L-1))dp[j+1]=true; } } if(dp[L])r.add(w); } return r; } }
