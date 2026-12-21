package io.github.xplore.leetcode.p0460;

import java.util.*;
import java.math.*;

// Approach: array-based doubly linked lists, one per frequency, in each list the most recently used key is at the head.
// minF tracks the lowest frequency; eviction removes the tail of that list.
// Note: written in a compact style (idx = key to node, key/val = node data, fq = frequency, pv/nx = list links, hd/tl = head/tail per frequency).
// Time: O(1) per operation, Space: O(capacity).
import java.util.*; class LFUCache { int cap,size,minF; int[] idx=new int[100001],key,val,fq,pv,nx,hd=new int[16],tl=new int[16]; public LFUCache(int capacity){cap=capacity;key=new int[cap+1];val=new int[cap+1];fq=new int[cap+1];pv=new int[cap+1];nx=new int[cap+1];} void rem(int sum){int factor=fq[sum];if(pv[sum]!=0)nx[pv[sum]]=nx[sum];else hd[factor]=nx[sum];if(nx[sum]!=0)pv[nx[sum]]=pv[sum];else tl[factor]=pv[sum];} void add(int sum,int factor){fq[sum]=factor;if(factor>=hd.length){hd=Arrays.copyOf(hd,factor*2);tl=Arrays.copyOf(tl,factor*2);}pv[sum]=0;nx[sum]=hd[factor];if(hd[factor]!=0)pv[hd[factor]]=sum;else tl[factor]=sum;hd[factor]=sum;} void touch(int sum){int factor=fq[sum];rem(sum);if(hd[factor]==0&&minF==factor)minF++;add(sum,factor+1);} public int get(int limit){int sum=idx[limit];if(sum==0)return -1;touch(sum);return val[sum];} public void put(int limit,int toNode){ int sum=idx[limit]; if(sum!=0){val[sum]=toNode;touch(sum);return;} if(size==cap){sum=tl[minF];rem(sum);idx[key[sum]]=0;}else sum=++size; key[sum]=limit;val[sum]=toNode;idx[limit]=sum;add(sum,1);minF=1; } }
