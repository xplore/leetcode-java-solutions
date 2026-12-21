package io.github.xplore.leetcode.p0715;

import java.util.*;
import java.math.*;

// Approach: keep disjoint sorted ranges in two arrays (L = left ends, R = right ends) and binary search; add/remove splices the arrays.
// Note: written in a compact style (f = binary search, rep = replace a range of entries, sz = number of ranges).
// Time: O(n) per update (array copy), O(log n) per query, Space: O(n).
import java.util.*;class RangeModule{int[] L=new int[1<<15],R=new int[1<<15];int sz;int f(int[] firstValues,int xCoordinate){int low=0,high=sz;while(low<high){int middle=(low+high)>>>1;if(firstValues[middle]>=xCoordinate)high=middle;else low=middle+1;}return low;}void rep(int index,int innerIndex,int first,int second,int count,int distance){int position=first<second?1:0,query=count<distance?1:0,target=position+query;System.arraycopy(L,innerIndex,L,index+target,sz-innerIndex);System.arraycopy(R,innerIndex,R,index+target,sz-innerIndex);if(position>0){L[index]=first;R[index]=second;}if(query>0){L[index+position]=count;R[index+position]=distance;}sz+=target-(innerIndex-index);}public RangeModule(){}public void addRange(int left,int right){int index=f(R,left),innerIndex=f(L,right+1);if(index<innerIndex){left=Math.min(left,L[index]);right=Math.max(right,R[innerIndex-1]);}rep(index,innerIndex,left,right,0,0);}public boolean queryRange(int left,int right){int index=f(L,left+1)-1;return index>=0&&R[index]>=right;}public void removeRange(int left,int right){int index=f(R,left+1),innerIndex=f(L,right);if(index<innerIndex)rep(index,innerIndex,L[index],left,right,R[innerIndex-1]);}}
