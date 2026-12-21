package io.github.xplore.leetcode.p1157;

import java.util.*;
import java.math.*;

// Approach: segment tree of Boyer-Moore majority candidates gives a candidate for any range; then positions per value (sorted) with binary search count its occurrences.
// Time: O(log n) per query, Space: O(n).
import java.util.*;

public class MajorityChecker {
    private final int size;
    private final int[] cand;
    private final int[] cnt;
    private final int[] startIdx;
    private final int[] pos;
    private final int max;

    // Build: pad to a power of two, bucket positions by value.
    public MajorityChecker(int[] arr) {
        int arrLength = arr.length;
        int otherSize = 1;
        while (otherSize < arrLength) otherSize <<= 1;
        size = otherSize;
        cand = new int[2 * otherSize];
        cnt = new int[2 * otherSize];
        int middle = 0;
        for (int toNode : arr) if (toNode > middle) middle = toNode;
        max = middle;
        startIdx = new int[middle + 2];
        for (int toNode : arr) startIdx[toNode + 1]++;
        for (int index = 0; index <= middle; index++) startIdx[index + 1] += startIdx[index];
        pos = new int[arrLength];
        int[] fill = new int[middle + 1];
        for (int arrIndex = 0; arrIndex < arrLength; arrIndex++) {
            int toNode = arr[arrIndex];
            pos[startIdx[toNode] + fill[toNode]++] = arrIndex;
            cand[otherSize + arrIndex] = toNode;
            cnt[otherSize + arrIndex] = 1;
        }
        // Merge children like Boyer-Moore voting: same candidate adds, different cancels.
        for (int index = otherSize - 1; index >= 1; index--) {
            int left = 2 * index, right = left + 1;
            if (cand[left] == cand[right]) {
                cand[index] = cand[left];
                cnt[index] = cnt[left] + cnt[right];
            } else if (cnt[left] >= cnt[right]) {
                cand[index] = cand[left];
                cnt[index] = cnt[left] - cnt[right];
            } else {
                cand[index] = cand[right];
                cnt[index] = cnt[right] - cnt[left];
            }
        }
    }

    // Combine the segment tree nodes covering the range into one candidate.
    public int query(int left, int right, int threshold) {
        int count = 0, otherCount = 0;
        int low = left + size, high = right + size + 1;
        while (low < high) {
            if ((low & 1) == 1) {
                int nextCandidate = cand[low], nextCount = cnt[low];
                low++;
                if (nextCandidate == count) otherCount += nextCount;
                else if (otherCount >= nextCount) otherCount -= nextCount;
                else { count = nextCandidate; otherCount = nextCount - otherCount; }
            }
            if ((high & 1) == 1) {
                high--;
                int nextCandidate = cand[high], nextCount = cnt[high];
                if (nextCandidate == count) otherCount += nextCount;
                else if (otherCount >= nextCount) otherCount -= nextCount;
                else { count = nextCandidate; otherCount = nextCount - otherCount; }
            }
            low >>= 1;
            high >>= 1;
        }
        // Verify the candidate by counting its occurrences in the range.
        if (otherCount == 0 || count > max) return -1;
        int sum = startIdx[count], element = startIdx[count + 1];
        int first = lowerBound(sum, element, left);
        int second = lowerBound(sum, element, right + 1);
        return second - first >= threshold ? count : -1;
    }

    // Lower bound: first index in [sum, element) whose position is >= the target.
    private int lowerBound(int sum, int element, int xCoordinate) {
        while (sum < element) {
            int mid = (sum + element) >>> 1;
            if (pos[mid] < xCoordinate) sum = mid + 1;
            else element = mid;
        }
        return sum;
    }
}
