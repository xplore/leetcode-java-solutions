package io.github.xplore.leetcode.p1449;

import java.util.*;
import java.math.*;

// Approach: Unbounded knapsack where mostDigits[totalCost] is the largest digit count that costs exactly totalCost.
// Then rebuild the number greedily, trying digit 9 down to 1 at each position so the result is the largest possible.
// Time: O(9 * target), Space: O(target)
import java.util.*;

public class Solution {
    public String largestNumber(int[] cost, int target) {
        // mostDigits[totalCost] = most digits that cost exactly totalCost, or -1 when impossible
        int[] mostDigits = new int[target + 1];
        Arrays.fill(mostDigits, -1);
        mostDigits[0] = 0;
        // fill the table: try every digit as the last digit added
        for (int totalCost = 1; totalCost <= target; totalCost++) {
            for (int digitIndex = 0; digitIndex < 9; digitIndex++) {
                int digitCost = cost[digitIndex];
                if (digitCost <= totalCost && mostDigits[totalCost - digitCost] >= 0) {
                    mostDigits[totalCost] = Math.max(mostDigits[totalCost], mostDigits[totalCost - digitCost] + 1);
                }
            }
        }
        // no digit combination spends exactly target
        if (mostDigits[target] < 0) {
            return "0";
        }
        // rebuild: at each position take the biggest digit that keeps the digit count optimal
        StringBuilder result = new StringBuilder(mostDigits[target]);
        int remainingCost = target;
        while (remainingCost > 0) {
            for (int digit = 9; digit >= 1; digit--) {
                int digitCost = cost[digit - 1];
                if (digitCost <= remainingCost
                        && mostDigits[remainingCost - digitCost] >= 0
                        && mostDigits[remainingCost - digitCost] + 1 == mostDigits[remainingCost]) {
                    result.append(digit);
                    remainingCost -= digitCost;
                    break;
                }
            }
        }
        return result.toString();
    }
}
