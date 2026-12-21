// Approach: binary search for the first index where citations[i] >= n - i; the h-index is the number of papers from there on.
// Time: O(log n), Space: O(1).
class Solution {
    public int hIndex(int[] citations) {
        int low = 0, high = citations.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (citations[middle] >= citations.length - middle) high = middle;
            else low = middle + 1;
        }
        return citations.length - low;
    }
}