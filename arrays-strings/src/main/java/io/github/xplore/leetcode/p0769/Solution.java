package io.github.xplore.leetcode.p0769;

import java.util.*;
import java.math.*;

// Approach: a chunk ends at index i when the maximum seen so far equals i.
// Time: O(n), Space: O(1).
public class Solution {
    public int maxChunksToSorted(int[] arr) {
        int max=0,chunks=0;
        for(int arrIndex=0;arrIndex<arr.length;arrIndex++) {
            max=Math.max(max,arr[arrIndex]);
            if(max==arrIndex) chunks++;
        }
        return chunks;
    }
}
