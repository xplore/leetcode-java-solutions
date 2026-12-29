package io.github.xplore.leetcode.p3455;

import java.util.*;
import java.math.*;

// Approach: Split p at its two stars into prefix, middle and suffix pieces. For each piece, KMP builds an array giving the
// next position at or after each index where the piece matches in s. For every start where the prefix matches, greedily
// jump to the earliest middle match and then the earliest suffix match, and keep the shortest total length.
// Time: O(|s| + |p|), Space: O(|s| + |p|)
import java.util.*;
public class Solution {
    public int shortestMatchingSubstring(String s, String p) {
        int textLength = s.length();
        int firstStar = p.indexOf('*');
        int secondStar = p.indexOf('*', firstStar + 1);
        int firstLength = firstStar;
        int middleLength = secondStar - firstStar - 1;
        int lastLength = p.length() - secondStar - 1;

        int[] firstMatch = buildNextMatch(s, p, 0, firstStar);
        int[] middleMatch = buildNextMatch(s, p, firstStar + 1, secondStar);
        int[] lastMatch = buildNextMatch(s, p, secondStar + 1, p.length());

        int noMatch = textLength + 1;
        int bestLength = Integer.MAX_VALUE;
        for (int start = 0; start <= textLength; start++) {
            // The first piece must match exactly at this start.
            if (firstMatch[start] != start) {
                continue;
            }
            // Earliest middle match after the first piece, then earliest last match after the middle piece.
            int middleStart = middleMatch[start + firstLength];
            if (middleStart == noMatch) {
                break;
            }
            int lastStart = lastMatch[middleStart + middleLength];
            if (lastStart == noMatch) {
                break;
            }
            bestLength = Math.min(bestLength, lastStart + lastLength - start);
        }
        return bestLength == Integer.MAX_VALUE ? -1 : bestLength;
    }

    // nextMatch[position] is the smallest start >= position where the pattern piece matches in text, or text length + 1.
    private int[] buildNextMatch(String text, String pattern, int patternStart, int patternEnd) {
        int textLength = text.length();
        int patternLength = patternEnd - patternStart;
        int noMatch = textLength + 1;
        int[] nextMatch = new int[textLength + 2];
        Arrays.fill(nextMatch, noMatch);

        // An empty piece matches everywhere.
        if (patternLength == 0) {
            for (int position = 0; position <= textLength; position++) {
                nextMatch[position] = position;
            }
            return nextMatch;
        }

        // KMP failure table of the piece.
        int[] failure = new int[patternLength];
        int matchedLength = 0;
        for (int position = 1; position < patternLength; position++) {
            while (matchedLength > 0
                    && pattern.charAt(patternStart + position) != pattern.charAt(patternStart + matchedLength)) {
                matchedLength = failure[matchedLength - 1];
            }
            if (pattern.charAt(patternStart + position) == pattern.charAt(patternStart + matchedLength)) {
                matchedLength++;
            }
            failure[position] = matchedLength;
        }

        // Scan the text and mark every start where the piece matches completely.
        matchedLength = 0;
        for (int textPosition = 0; textPosition < textLength; textPosition++) {
            char currentChar = text.charAt(textPosition);
            while (matchedLength > 0 && currentChar != pattern.charAt(patternStart + matchedLength)) {
                matchedLength = failure[matchedLength - 1];
            }
            if (currentChar == pattern.charAt(patternStart + matchedLength)) {
                matchedLength++;
            }
            if (matchedLength == patternLength) {
                int matchStart = textPosition - patternLength + 1;
                nextMatch[matchStart] = matchStart;
                matchedLength = failure[matchedLength - 1];
            }
        }

        // Fill the gaps from the right so every index points to the next match.
        for (int position = textLength; position >= 0; position--) {
            if (nextMatch[position] != position) {
                nextMatch[position] = nextMatch[position + 1];
            }
        }
        return nextMatch;
    }
}
