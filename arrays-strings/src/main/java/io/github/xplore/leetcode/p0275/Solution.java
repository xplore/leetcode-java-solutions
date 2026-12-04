package io.github.xplore.leetcode.p0275;

import java.util.*;
import java.math.*;

public class Solution {
    public int hIndex(int[] citations) {
        int low = 0, high = citations.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (citations[middle] >= citations.length - middle) high = middle;
            else low = middle + 1;
        }
        return citations.length - low;
    }
}
