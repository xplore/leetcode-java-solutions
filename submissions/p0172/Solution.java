// Approach: trailing zeros come from factors of 5; count n/5 + n/25 + n/125 + ...
// Time: O(log n), Space: O(1).
class Solution {
    public int trailingZeroes(int number) {
        int zeros = 0;
        while (number > 0) {
            number /= 5;
            zeros += number;
        }
        return zeros;
    }
}