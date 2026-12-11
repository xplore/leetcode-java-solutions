package io.github.xplore.leetcode.p0768;

import java.util.*;
import java.math.*;

public class Solution {
    public int maxChunksToSorted(int[] arr) {
        int[] stack = new int[arr.length];
        int top = 0;
        for (int x : arr) {
            if (top == 0 || x >= stack[top - 1]) {
                stack[top++] = x;
            } else {
                int max = stack[--top];
                while (top > 0 && stack[top - 1] > x) {
                    top--;
                }
                stack[top++] = max;
            }
        }
        return top;
    }
}
