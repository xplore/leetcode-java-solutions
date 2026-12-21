package io.github.xplore.leetcode.p0777;

import java.util.*;
import java.math.*;

// Approach: two pointers skipping 'X'. Remaining letters must match in order; 'L' can only move left and 'R' only right.
// Time: O(n), Space: O(1).
public class Solution {
    public boolean canTransform(String start, String result) {
        int startLength=start.length(),index=0,innerIndex=0;
        while(true) {
            // Skip blanks in both strings.
            while(index<startLength && start.charAt(index)=='X') index++;
            while(innerIndex<startLength && result.charAt(innerIndex)=='X') innerIndex++;
            if(index==startLength || innerIndex==startLength) return index==startLength && innerIndex==startLength;
            char character=start.charAt(index);
            // Letters must match; L cannot move right and R cannot move left.
            if(character!=result.charAt(innerIndex) || (character=='L' && index<innerIndex) || (character=='R' && index>innerIndex)) return false;
            index++; innerIndex++;
        }
    }
}
