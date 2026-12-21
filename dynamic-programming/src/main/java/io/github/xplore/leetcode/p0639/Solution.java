package io.github.xplore.leetcode.p0639;

import java.util.*;
import java.math.*;

// Approach: DP with three counters: ways with nothing pending, a pending '1' (can pair with next digit 0-9 or *) and a pending '2' (next digit 0-6 or *). '*' expands to 9 digits.
// Time: O(n), Space: O(1).
public class Solution { public int numDecodings(String text) { long modulus = 1000000007L; long completeWays = 1, pendingOneWays = 0, pendingTwoWays = 0; for (int charIndex = 0; charIndex < text.length(); charIndex++) { char character = text.charAt(charIndex); long nextCompleteWays, nextPendingOneWays, nextPendingTwoWays; if (character == '*') { nextCompleteWays = 9 * completeWays + 9 * pendingOneWays + 6 * pendingTwoWays; nextPendingOneWays = completeWays; nextPendingTwoWays = completeWays; } else { nextCompleteWays = (character > '0' ? completeWays : 0) + pendingOneWays + (character <= '6' ? pendingTwoWays : 0); nextPendingOneWays = character == '1' ? completeWays : 0; nextPendingTwoWays = character == '2' ? completeWays : 0; } completeWays = nextCompleteWays % modulus; pendingOneWays = nextPendingOneWays; pendingTwoWays = nextPendingTwoWays; } return (int) completeWays; } }
