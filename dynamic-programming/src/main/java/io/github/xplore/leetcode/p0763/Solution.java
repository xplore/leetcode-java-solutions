package io.github.xplore.leetcode.p0763;

import java.util.*;
import java.math.*;

// Approach: record the last index of each letter; extend the current part to the farthest last occurrence and cut when the scan reaches it.
// Time: O(n), Space: O(1).
public class Solution {
    public List<Integer> partitionLabels(String text) {
        int[] last = new int[26];
        for (int charIndex=0;charIndex<text.length();charIndex++) last[text.charAt(charIndex)-'a']=charIndex;
        List<Integer> result = new ArrayList<>();
        int start=0,end=0;
        for (int charIndex=0;charIndex<text.length();charIndex++) {
            // The partition must reach the last occurrence of every letter in it.
            end=Math.max(end,last[text.charAt(charIndex)-'a']);
            // All letters in this part end here: cut.
            if (charIndex==end) { result.add(charIndex-start+1); start=charIndex+1; }
        }
        return result;
    }
}
