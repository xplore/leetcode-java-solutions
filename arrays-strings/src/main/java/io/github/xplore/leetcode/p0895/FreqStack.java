package io.github.xplore.leetcode.p0895;

import java.util.*;
import java.math.*;

// Approach: one stack per frequency stored as linked lists in arrays (head[f] = top element of frequency f). Pop takes from the highest non-empty frequency.
// Note: written in a compact style (freq = value to count, val/nxt/head = linked list nodes, cnt = node counter, max = highest frequency).
// Time: O(1) per operation, Space: O(n).
public class FreqStack { private final java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>(); private final int[] val = new int[20005]; private final int[] nxt = new int[20005]; private final int[] head = new int[20005]; private int cnt = 0, max = 0; public FreqStack() { } public void push(int value) { int factor = freq.merge(value, 1, Integer::sum); if (factor > max) max = factor; cnt++; val[cnt] = value; nxt[cnt] = head[factor]; head[factor] = cnt; } public int pop() { int node = head[max]; int value = val[node]; head[max] = nxt[node]; if (head[max] == 0) max--; freq.merge(value, -1, Integer::sum); return value; } }
