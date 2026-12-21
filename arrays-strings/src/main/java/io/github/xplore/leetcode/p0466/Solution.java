package io.github.xplore.leetcode.p0466;

import java.util.*;
import java.math.*;

// Approach: precompute, for every starting position in the second string, where we end up and how many full copies are completed after scanning one copy of the first string.
// Then simulate the repetitions of the first string using this table.
// Note: written in a compact style on one line.
// Time: O(len1 * len2 + repeats1), Space: O(len2).
public class Solution { public int getMaxRepetitions(String firstText,int firstRepeatCount,String secondText,int secondRepeatCount){ char[] chars=firstText.toCharArray(),otherChars=secondText.toCharArray(); int firstLength=chars.length,secondLength=otherChars.length; int[] nextPosition=new int[secondLength],completedCount=new int[secondLength]; for(int innerIndex=0;innerIndex<secondLength;innerIndex++){int position=innerIndex,count=0;for(int index=0;index<firstLength;index++)if(chars[index]==otherChars[position]){if(++position==secondLength){position=0;count++;}}nextPosition[innerIndex]=position;completedCount[innerIndex]=count;} long tot=0; int innerIndex=0; for(int index=0;index<firstRepeatCount;index++){tot+=completedCount[innerIndex];innerIndex=nextPosition[innerIndex];} return (int)(tot/secondRepeatCount); } }
