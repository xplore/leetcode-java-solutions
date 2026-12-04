package io.github.xplore.leetcode.p0460;

import java.util.*;
import java.math.*;

import java.util.*; class LFUCache { int cap,size,minF; int[] idx=new int[100001],key,val,fq,pv,nx,hd=new int[16],tl=new int[16]; public LFUCache(int capacity){cap=capacity;key=new int[cap+1];val=new int[cap+1];fq=new int[cap+1];pv=new int[cap+1];nx=new int[cap+1];} void rem(int s){int f=fq[s];if(pv[s]!=0)nx[pv[s]]=nx[s];else hd[f]=nx[s];if(nx[s]!=0)pv[nx[s]]=pv[s];else tl[f]=pv[s];} void add(int s,int f){fq[s]=f;if(f>=hd.length){hd=Arrays.copyOf(hd,f*2);tl=Arrays.copyOf(tl,f*2);}pv[s]=0;nx[s]=hd[f];if(hd[f]!=0)pv[hd[f]]=s;else tl[f]=s;hd[f]=s;} void touch(int s){int f=fq[s];rem(s);if(hd[f]==0&&minF==f)minF++;add(s,f+1);} public int get(int k){int s=idx[k];if(s==0)return -1;touch(s);return val[s];} public void put(int k,int v){ int s=idx[k]; if(s!=0){val[s]=v;touch(s);return;} if(size==cap){s=tl[minF];rem(s);idx[key[s]]=0;}else s=++size; key[s]=k;val[s]=v;idx[k]=s;add(s,1);minF=1; } }
