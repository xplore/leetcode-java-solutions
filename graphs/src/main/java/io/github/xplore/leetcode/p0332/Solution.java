package io.github.xplore.leetcode.p0332;

import java.util.*;
import java.math.*;

import java.util.*;
public class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> routes = new HashMap<>();
        for (List<String> ticket : tickets) {
            routes.computeIfAbsent(ticket.get(0), key -> new PriorityQueue<>()).add(ticket.get(1));
        }
        ArrayDeque<String> stack = new ArrayDeque<>();
        List<String> result = new ArrayList<>(tickets.size() + 1);
        stack.push("JFK");
        while (!stack.isEmpty()) {
            PriorityQueue<String> destinations = routes.get(stack.peek());
            if (destinations == null || destinations.isEmpty()) result.add(stack.pop());
            else stack.push(destinations.remove());
        }
        Collections.reverse(result);
        return result;
    }
}
