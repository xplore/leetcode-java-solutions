package io.github.xplore.leetcode.p0483;

import java.util.*;
import java.math.*;

// Approach: a number n is 111...1 in base b with m+1 digits. For each possible length (from long to short), binary search the base.
// The first base found for the largest length is the smallest.
// Note: written in a compact style on one line.
// Time: O(log^2 n), Space: O(1).
import java.util.*;class Solution{public String smallestGoodBase(String text){long size=Long.parseLong(text);for(int middle=62;middle>=2;middle--){long low=2,high=(long)Math.pow(size,1.0/middle)+1;while(low<=high){long count=(low+high)>>>1;long sum=1,position=1;boolean over=false;for(int index=0;index<middle;index++){if(position>size/count){over=true;break;}position*=count;sum+=position;if(sum>size){over=true;break;}}if(over)high=count-1;else if(sum==size)return Long.toString(count);else low=count+1;}}return Long.toString(size-1);}}
