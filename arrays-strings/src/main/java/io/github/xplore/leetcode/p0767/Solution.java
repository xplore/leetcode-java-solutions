package io.github.xplore.leetcode.p0767;

import java.util.*;
import java.math.*;

// Approach: greedy placement. Place the most frequent letter in even positions, then fill the remaining letters (wrapping to odd positions).
// Impossible if the most frequent letter exceeds half rounded up.
// Time: O(n), Space: O(n).
public class Solution {
    public String reorganizeString(String text) {
        int[] count=new int[26];
        for (int charIndex=0;charIndex<text.length();charIndex++) count[text.charAt(charIndex)-'a']++;
        int most=0;
        for (int index=1;index<26;index++) if(count[index]>count[most]) most=index;
        // Too frequent: cannot be separated.
        if(count[most]>(text.length()+1)/2) return "";
        char[] result=new char[text.length()];
        int position=0;
        // Most frequent letter at positions 0, 2, 4, ...
        while(count[most]>0) {
            result[position]=(char)('a'+most); position+=2; count[most]--;
        }
        // Remaining letters continue on even positions, then wrap to odd ones.
        for(int columnIndex=0;columnIndex<26;columnIndex++) while(count[columnIndex]>0) {
            if(position>=result.length) position=1;
            result[position]=(char)('a'+columnIndex); position+=2; count[columnIndex]--;
        }
        return new String(result);
    }
}
