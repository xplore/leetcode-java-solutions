package io.github.xplore.leetcode.p0691;

import java.util.*;
import java.math.*;

// Approach: bitmask DP over which characters of the target are covered. From each reachable mask, apply every sticker that contains the first uncovered letter
// (covering as many remaining letters as possible).
// Note: written in a compact style on one line.
// Time: O(2^t * s * t), Space: O(2^t).
import java.util.*;class Solution{public int minStickers(String[] stickers,String target){int targetLength=target.length(),factor=1<<targetLength,stickersLength=stickers.length;int[][] table=new int[stickersLength][26];for(int stickersIndex=0;stickersIndex<stickersLength;stickersIndex++)for(char character:stickers[stickersIndex].toCharArray())table[stickersIndex][character-'a']++;int[] values=new int[targetLength];for(int targetIndex=0;targetIndex<targetLength;targetIndex++)values[targetIndex]=target.charAt(targetIndex)-'a';int[] memo=new int[factor];Arrays.fill(memo,99);memo[0]=0;int[] otherValues=new int[26];for(int middle=0;middle<factor-1;middle++){if(memo[middle]>=99)continue;int otherFactor=Integer.numberOfTrailingZeros(~middle);for(int stickersIndex=0;stickersIndex<stickersLength;stickersIndex++){if(table[stickersIndex][values[otherFactor]]==0)continue;System.arraycopy(table[stickersIndex],0,otherValues,0,26);int newMask=middle;for(int targetIndex=0;targetIndex<targetLength;targetIndex++)if((newMask>>targetIndex&1)==0&&otherValues[values[targetIndex]]>0){otherValues[values[targetIndex]]--;newMask|=1<<targetIndex;}if(memo[newMask]>memo[middle]+1)memo[newMask]=memo[middle]+1;}}return memo[factor-1]>=99?-1:memo[factor-1];}}
