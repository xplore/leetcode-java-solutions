package io.github.xplore.leetcode.p0927;

import java.util.*;
import java.math.*;

public class Solution {
    public int[] threeEqualParts(int[] arr) {
        int n = arr.length, ones = 0;
        for (int v : arr) ones += v;
        if (ones == 0) return new int[]{0, n - 1};
        if (ones % 3 != 0) return new int[]{-1, -1};
        int per = ones / 3;
        int i1 = -1, i2 = -1, i3 = -1, c = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                c++;
                if (c == 1) i1 = i;
                else if (c == per + 1) i2 = i;
                else if (c == 2 * per + 1) i3 = i;
            }
        }
        int len = n - i3;
        if (i1 + len > i2 || i2 + len > i3) return new int[]{-1, -1};
        for (int k = 0; k < len; k++) {
            if (arr[i1 + k] != arr[i2 + k] || arr[i2 + k] != arr[i3 + k]) return new int[]{-1, -1};
        }
        return new int[]{i1 + len - 1, i2 + len};
    }
}
