package io.github.xplore.leetcode.p0629;

import java.util.*;
import java.math.*;

// Approach: DP over array length with a sliding-window sum: f(n, k) = f(n, k-1) + f(n-1, k) - f(n-1, k-n).
// Two rows are reused.
// Note: written in a compact style on one line.
// Time: O(n * k), Space: O(k).
public class Solution{public int kInversePairs(int size,int pairCount){int modulus=1000000007;int[] firstValues=new int[pairCount+1],secondValues=new int[pairCount+1];firstValues[0]=1;for(int index=2;index<=size;index++){secondValues[0]=1;for(int innerIndex=1;innerIndex<=pairCount;innerIndex++){int toNode=secondValues[innerIndex-1]+firstValues[innerIndex];if(toNode>=modulus)toNode-=modulus;if(innerIndex>=index){toNode-=firstValues[innerIndex-index];if(toNode<0)toNode+=modulus;}secondValues[innerIndex]=toNode;}int[] values=firstValues;firstValues=secondValues;secondValues=values;}return firstValues[pairCount];}}
