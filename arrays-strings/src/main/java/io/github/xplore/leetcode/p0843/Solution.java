package io.github.xplore.leetcode.p0843;

import java.util.*;
import java.math.*;

import java.util.*;

public class Solution {
    public void findSecretWord(String[] words, Master master) {
        List<String> cand = new ArrayList<>(Arrays.asList(words));
        List<String> all = Arrays.asList(words);
        while (!cand.isEmpty()) {
            String best = cand.get(0);
            int bestWorst = Integer.MAX_VALUE, bestSq = Integer.MAX_VALUE;
            for (String w : all) {
                int[] cnt = new int[7];
                for (String o : cand) cnt[match(w, o)]++;
                int worst = 0, sq = 0;
                for (int c : cnt) {
                    worst = Math.max(worst, c);
                    sq += c * c;
                }
                if (cnt[6] == 0) sq += 1;
                if (worst < bestWorst || (worst == bestWorst && sq < bestSq)) {
                    bestWorst = worst;
                    bestSq = sq;
                    best = w;
                }
            }
            int res = master.guess(best);
            if (res == best.length()) return;
            List<String> next = new ArrayList<>();
            for (String o : cand) if (match(best, o) == res) next.add(o);
            cand = next;
        }
    }

    private int match(String a, String b) {
        int c = 0;
        for (int i = 0; i < a.length(); i++) if (a.charAt(i) == b.charAt(i)) c++;
        return c;
    }
}
