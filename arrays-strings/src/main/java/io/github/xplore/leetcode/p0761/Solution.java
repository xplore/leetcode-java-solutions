package io.github.xplore.leetcode.p0761;

import java.util.*;
import java.math.*;

// Approach: split the string into top-level special blocks (balance returns to 0), recursively maximise each block's inside, sort blocks in descending order and concatenate.
// Time: O(n^2), Space: O(n).
import java.util.*;

public class Solution {
    public String makeLargestSpecial(String text) {
        int textLength = text.length();
        List<String> parts = new ArrayList<>();
        int bal = 0, start = 0;
        for (int textIndex = 0; textIndex < textLength; textIndex++) {
            // 1 counts as +1 and 0 as -1; balance 0 ends a block.
            bal += text.charAt(textIndex) == '1' ? 1 : -1;
            if (bal == 0) {
                // Block = '1' + best arrangement of the inside + '0'.
                parts.add("1" + makeLargestSpecial(text.substring(start + 1, textIndex)) + "0");
                start = textIndex + 1;
            }
        }
        // Largest lexicographic order puts the biggest blocks first.
        if (parts.size() > 1) {
            Collections.sort(parts, Collections.reverseOrder());
        }
        StringBuilder builder = new StringBuilder(textLength);
        for (String part : parts) {
            builder.append(part);
        }
        return builder.toString();
    }
}
