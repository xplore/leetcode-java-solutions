package io.github.xplore.leetcode.p0668;

import java.util.*;
import java.math.*;

// Approach: binary search the answer value; count the table entries <= mid by summing min(mid / row, columns) over rows.
// Time: O(m log(m*n)), Space: O(1).
public class Solution { public int findKthNumber(int rows, int columns, int rank) { if (rows > columns) { int target = rows; rows = columns; columns = target; } int low = 1, high = rows * columns; while (low < high) { int mid = (low + high) >>> 1; int smallerCount = 0; for (int otherIndex = 1; otherIndex <= rows; otherIndex++) { int query = mid / otherIndex; if (query == 0) break; smallerCount += query < columns ? query : columns; } if (smallerCount >= rank) high = mid; else low = mid + 1; } return low; } }
