package io.github.xplore.leetcode.p1411;

import java.util.*;
import java.math.*;

// Approach: Each row is either two-colour (pattern ABA) or three-colour (pattern ABC).
// Track how many ways end in each type and apply the fixed transitions row by row.
// Time: O(n), Space: O(1)
public class Solution {
    public int numOfWays(int n) {
        final long modulo = 1_000_000_007L;
        int rowCount = n;
        // First row: 6 patterns of each type
        long twoColourRows = 6;
        long threeColourRows = 6;

        // Each next row: ABA follows from 3 ABA or 2 ABC, ABC follows from 2 ABA or 2 ABC
        for (int rowIndex = 1; rowIndex < rowCount; rowIndex++) {
            long nextTwoColour = (3 * twoColourRows + 2 * threeColourRows) % modulo;
            long nextThreeColour = (2 * twoColourRows + 2 * threeColourRows) % modulo;
            twoColourRows = nextTwoColour;
            threeColourRows = nextThreeColour;
        }
        return (int) ((twoColourRows + threeColourRows) % modulo);
    }
}
