package io.github.xplore.leetcode.p1001;

import java.util.*;
import java.math.*;

// Approach: hash sets/counters for lamps per row, column and both diagonals; each query checks if any is lit, then turns off lamps in its 3x3 neighbourhood.
// Time: O(L + Q), Space: O(L).
import java.util.*;

public class Solution {
    public int[] gridIllumination(int gridSize, int[][] lamps, int[][] queries) {
        // Distinct lamp positions.
        Set<Long> otherLamps = new HashSet<>();
        Map<Integer, Integer> row = new HashMap<>(), col = new HashMap<>(), diagonalCounts = new HashMap<>(), antiDiagonalCounts = new HashMap<>();
        for (int[] lamp : lamps) {
            if (otherLamps.add((long) lamp[0] * gridSize + lamp[1])) {
                row.merge(lamp[0], 1, Integer::sum);
                col.merge(lamp[1], 1, Integer::sum);
                diagonalCounts.merge(lamp[0] - lamp[1], 1, Integer::sum);
                antiDiagonalCounts.merge(lamp[0] + lamp[1], 1, Integer::sum);
            }
        }
        // A cell is lit if any line through it has a lamp.
        int[] res = new int[queries.length];
        for (int queryIndex = 0; queryIndex < queries.length; queryIndex++) {
            int otherRow = queries[queryIndex][0], column = queries[queryIndex][1];
            if (row.containsKey(otherRow) || col.containsKey(column) || diagonalCounts.containsKey(otherRow - column) || antiDiagonalCounts.containsKey(otherRow + column)) {
                res[queryIndex] = 1;
            }
            // Turn off lamps in the 3x3 block around the query.
            for (int index = otherRow - 1; index <= otherRow + 1; index++) {
                for (int innerIndex = column - 1; innerIndex <= column + 1; innerIndex++) {
                    if (index < 0 || innerIndex < 0 || index >= gridSize || innerIndex >= gridSize) continue;
                    if (otherLamps.remove((long) index * gridSize + innerIndex)) {
                        dec(row, index);
                        dec(col, innerIndex);
                        dec(diagonalCounts, index - innerIndex);
                        dec(antiDiagonalCounts, index + innerIndex);
                    }
                }
            }
        }
        return res;
    }

    private void dec(Map<Integer, Integer> map, int key) {
        int toNode = map.get(key);
        if (toNode == 1) {
            map.remove(key);
        } else {
            map.put(key, toNode - 1);
        }
    }
}
