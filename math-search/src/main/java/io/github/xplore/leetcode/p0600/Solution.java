package io.github.xplore.leetcode.p0600;

import java.util.*;
import java.math.*;

// Approach: Fibonacci-based digit DP. values[i] = count of i-bit numbers without consecutive ones.
// Walk the bits of n from the top: each set bit adds the count of smaller numbers, and two consecutive set bits stop the scan.
// Time: O(log n), Space: O(1).
public class Solution{public int findIntegers(int limit){int[] values=new int[32];values[0]=1;values[1]=2;for(int index=2;index<32;index++)values[index]=values[index-1]+values[index-2];int ans=0,prev=0;for(int index=30;index>=0;index--){if(((limit>>index)&1)==1){ans+=values[index];if(prev==1)return ans;prev=1;}else prev=0;}return ans+1;}}
