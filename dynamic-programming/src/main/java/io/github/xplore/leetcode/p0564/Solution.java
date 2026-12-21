package io.github.xplore.leetcode.p0564;

import java.util.*;
import java.math.*;

// Approach: the closest palindrome is one of five candidates: 10^len + 1, 10^(len-1) - 1, and the mirrored first half (+1, 0, -1).
// Pick the closest, preferring the smaller on ties.
// Note: written in a compact style on one line (mk mirrors the left half to build a palindrome).
// Time: O(len), Space: O(len).
public class Solution{long mk(long position,int left){String text=Long.toString(position);StringBuilder builder=new StringBuilder(text);int element=(left%2==1)?text.length()-1:text.length();for(int index=element-1;index>=0;index--)builder.append(text.charAt(index));return builder.length()>18?-1:Long.parseLong(builder.toString());}public String nearestPalindromic(String text){int textLength=text.length();long toNode=Long.parseLong(text);long first=1;for(int textIndex=0;textIndex<textLength;textIndex++)first*=10;long second=first/10;long[] candidates=new long[5];candidates[0]=first+1;candidates[1]=second-1;long pre=Long.parseLong(text.substring(0,(textLength+1)/2));for(int direction=-1;direction<=1;direction++)candidates[2+direction+1]=mk(pre+direction,textLength);long best=-1,bestDifference=Long.MAX_VALUE;for(long candidate:candidates){if(candidate==toNode||candidate<0)continue;long distance=candidate>toNode?candidate-toNode:toNode-candidate;if(distance<bestDifference||(distance==bestDifference&&candidate<best)){bestDifference=distance;best=candidate;}}return Long.toString(best);}}
