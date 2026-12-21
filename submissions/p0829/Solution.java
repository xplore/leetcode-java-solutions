// Approach: N = k*a + k(k-1)/2 for k consecutive numbers starting at a >= 1; count the k for which a is a positive integer.
// Time: O(sqrt n), Space: O(1).
class Solution {
    public int consecutiveNumbersSum(int total) {
        int ways = 0;
        for (long thirdIndex = 1; thirdIndex * (thirdIndex + 1) / 2 <= total; thirdIndex++) {
            if ((total - thirdIndex * (thirdIndex - 1) / 2) % thirdIndex == 0) ways++;
        }
        return ways;
    }
}