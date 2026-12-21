package io.github.xplore.leetcode.p0936;

import java.util.*;
import java.math.*;

// Approach: work backwards. Repeatedly find a window in the target matching the stamp (with '?' wildcards for already stamped letters) and replace it with '?';
// the reversed list of window positions is the stamping order.
// Time: O(n * (n - m) * m) worst case, Space: O(n).
import java.util.*;

public class Solution {
    public int[] movesToStamp(String stamp, String target) {
        int stampLength = stamp.length(), targetLength = target.length();
        char[] chars = stamp.toCharArray(), otherChars = target.toCharArray();
        boolean[] done = new boolean[targetLength - stampLength + 1];
        int[] order = new int[targetLength];
        int cnt = 0, replaced = 0;
        boolean progress = true;
        while (progress && replaced < targetLength) {
            progress = false;
            // Try every window that was not stamped yet.
            for (int index = 0; index <= targetLength - stampLength; index++) {
                if (done[index]) continue;
                int real = 0;
                boolean isValid = true;
                // Window must match the stamp except at already-wildcard positions, and have at least one real letter.
                for (int stampIndex = 0; stampIndex < stampLength; stampIndex++) {
                    if (otherChars[index + stampIndex] == '?') continue;
                    if (otherChars[index + stampIndex] != chars[stampIndex]) { isValid = false; break; }
                    real++;
                }
                if (!isValid || real == 0) continue;
                // Replace the window with wildcards.
                for (int stampIndex = 0; stampIndex < stampLength; stampIndex++) otherChars[index + stampIndex] = '?';
                done[index] = true;
                order[cnt++] = index;
                replaced += real;
                progress = true;
            }
        }
        if (replaced < targetLength) return new int[0];
        int[] res = new int[cnt];
        // Stamping order is the reverse of the removal order.
        for (int index = 0; index < cnt; index++) res[index] = order[cnt - 1 - index];
        return res;
    }
}
