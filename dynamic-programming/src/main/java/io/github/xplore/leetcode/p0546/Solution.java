package io.github.xplore.leetcode.p0546;

import java.util.*;
import java.math.*;

// Approach: interval DP with memoisation f(left, right, extra): the best score for boxes left..right when 'extra' boxes of the left colour are attached before it.
// Consecutive equal boxes are first compressed into runs (v = colour, c = run length).
// Note: written in a compact style (f = recursive solver, v/c = run colours/lengths, R = number of runs, K = memo stride).
// Time: O(n^4) worst case, Space: O(n^3).
public class Solution{int[] v,c,memo;int R,K;int f(int left,int right,int extraCount){if(left>right)return 0;int identifier=(left*R+right)*K+extraCount;if(memo[identifier]!=0)return memo[identifier];int res=(c[left]+extraCount)*(c[left]+extraCount)+f(left+1,right,0);for(int middle=left+1;middle<=right;middle++){if(v[middle]==v[left]){int candidate=f(left+1,middle-1,0)+f(middle,right,extraCount+c[left]);if(candidate>res)res=candidate;}}return memo[identifier]=res;}public int removeBoxes(int[] boxes){int boxesLength=boxes.length;v=new int[boxesLength];c=new int[boxesLength];R=0;for(int boxesIndex=0;boxesIndex<boxesLength;boxesIndex++){if(R>0&&v[R-1]==boxes[boxesIndex])c[R-1]++;else{v[R]=boxes[boxesIndex];c[R]=1;R++;}}K=boxesLength+1;memo=new int[R*R*K];return f(0,R-1,0);}}
