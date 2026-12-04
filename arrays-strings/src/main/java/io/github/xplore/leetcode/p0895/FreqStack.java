package io.github.xplore.leetcode.p0895;

import java.util.*;
import java.math.*;

public class FreqStack { private final java.util.HashMap<Integer, Integer> freq = new java.util.HashMap<>(); private final int[] val = new int[20005]; private final int[] nxt = new int[20005]; private final int[] head = new int[20005]; private int cnt = 0, max = 0; public FreqStack() { } public void push(int x) { int f = freq.merge(x, 1, Integer::sum); if (f > max) max = f; cnt++; val[cnt] = x; nxt[cnt] = head[f]; head[f] = cnt; } public int pop() { int node = head[max]; int x = val[node]; head[max] = nxt[node]; if (head[max] == 0) max--; freq.merge(x, -1, Integer::sum); return x; } }
