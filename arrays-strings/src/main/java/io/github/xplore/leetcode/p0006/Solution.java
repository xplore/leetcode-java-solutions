package io.github.xplore.leetcode.p0006;

import java.util.*;
import java.math.*;

// Approach: simulate writing the text row by row in a zigzag.
// We bounce a row pointer between the first and last row and append each character to its row,
// then join the rows.
// Time: O(n), Space: O(n).
public class Solution {
    public String convert(String text, int numRows) {
        // Zigzag with one row (or more rows than characters) leaves the text unchanged.
        if (numRows == 1 || numRows >= text.length()) {
            return text;
        }
        // One builder per row.
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int index = 0; index < numRows; index++) {
            rows[index] = new StringBuilder();
        }

        int row = 0;
        int direction = 1;
        // Walk through the text, appending each character to the current row.
        for (int charIndex = 0; charIndex < text.length(); charIndex++) {
            rows[row].append(text.charAt(charIndex));
            // Bounce at the top and bottom rows.
            if (row == 0) {
                direction = 1;
            } else if (row == numRows - 1) {
                direction = -1;
            }
            row += direction;
        }

        // Concatenate all rows from top to bottom.
        StringBuilder result = new StringBuilder(text.length());
        for (StringBuilder line : rows) {
            result.append(line);
        }
        return result.toString();
    }
}
