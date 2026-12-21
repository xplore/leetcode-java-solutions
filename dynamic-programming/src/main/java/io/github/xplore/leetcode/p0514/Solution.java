package io.github.xplore.leetcode.p0514;

import java.util.*;
import java.math.*;

// Approach: DP over key characters: memo[i] = minimum steps if the current key character is at ring position i.
// Transition cost = circular distance between positions; add one step per button press.
// Note: written in a compact style on one line.
// Time: O(k * n^2), Space: O(n).
public class Solution{public int findRotateSteps(String ring,String key){int ringLength=ring.length(),keyLength=key.length();int INF=1<<29;int[] memo=new int[ringLength],nextMemo=new int[ringLength];for(int ringIndex=1;ringIndex<ringLength;ringIndex++)memo[ringIndex]=INF;for(int keyIndex=0;keyIndex<keyLength;keyIndex++){char character=key.charAt(keyIndex);for(int ringIndex=0;ringIndex<ringLength;ringIndex++){if(ring.charAt(ringIndex)!=character){nextMemo[ringIndex]=INF;continue;}int best=INF;for(int position=0;position<ringLength;position++){if(memo[position]>=INF)continue;int distance=ringIndex>position?ringIndex-position:position-ringIndex;if(ringLength-distance<distance)distance=ringLength-distance;if(memo[position]+distance<best)best=memo[position]+distance;}nextMemo[ringIndex]=best;}int[] tmp=memo;memo=nextMemo;nextMemo=tmp;}int right=INF;for(int ringIndex=0;ringIndex<ringLength;ringIndex++)if(memo[ringIndex]<right)right=memo[ringIndex];return right+keyLength;}}
