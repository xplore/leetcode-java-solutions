package io.github.xplore.leetcode.p0710;

import java.util.*;
import java.math.*;

// Approach: remap blacklisted numbers below the cut-off m = n - |blacklist| to the whitelisted numbers in [m, n).
// Picking a random number in [0, m): if it is blacklisted, return its mapped replacement.
// Note: written in a compact style (m = cut-off, k = sorted blacklisted keys below m, v = their replacements).
// Time: O(log b) per pick, Space: O(b).
import java.util.*;class Solution{int m;int[] k,v;Random r=new Random();public Solution(int count,int[] secondValues){m=count-secondValues.length;Arrays.sort(secondValues);int otherCount=0;while(otherCount<secondValues.length&&secondValues[otherCount]<m)otherCount++;k=new int[otherCount];v=new int[otherCount];int query=otherCount,candidate=m;for(int otherIndex=0;otherIndex<otherCount;otherIndex++){k[otherIndex]=secondValues[otherIndex];while(query<secondValues.length&&secondValues[query]==candidate){query++;candidate++;}v[otherIndex]=candidate++;}}public int pick(){int candidate=r.nextInt(m);int index=Arrays.binarySearch(k,candidate);return index>=0?v[index]:candidate;}}
