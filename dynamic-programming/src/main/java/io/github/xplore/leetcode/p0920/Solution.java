package io.github.xplore.leetcode.p0920;

import java.util.*;
import java.math.*;

// Approach: DP where memo[j] = playlists of the current length using j distinct songs. A new song has (n - j + 1) choices; a repeated song has max(j - k, 0) choices.
// Note: written in a compact style on one line.
// Time: O(goal * n), Space: O(n).
public class Solution { public int numMusicPlaylists(int songs, int goal, int gap) { final long modulus = 1000000007L; long[] memo = new long[songs + 1]; memo[0] = 1; for (int index = 1; index <= goal; index++) { for (int innerIndex = Math.min(index, songs); innerIndex >= 1; innerIndex--) { memo[innerIndex] = (memo[innerIndex - 1] * (songs - innerIndex + 1) + memo[innerIndex] * Math.max(innerIndex - gap, 0)) % modulus; } memo[0] = 0; } return (int) memo[songs]; } }
