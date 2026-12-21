package io.github.xplore.leetcode.p0332;

import java.util.*;
import java.math.*;

// Approach: Hierholzer's algorithm for an Eulerian path.
// Visit destinations in lexical order (min-heap); when a city has no unused tickets, add it to the result; the final route is the reverse.
// Time: O(E log E), Space: O(E).
import java.util.*;
public class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        // Tickets from each airport, smallest destination first.
        Map<String, PriorityQueue<String>> routes = new HashMap<>();
        for (List<String> ticket : tickets) {
            routes.computeIfAbsent(ticket.get(0), key -> new PriorityQueue<>()).add(ticket.get(1));
        }
        ArrayDeque<String> stack = new ArrayDeque<>();
        List<String> result = new ArrayList<>(tickets.size() + 1);
        stack.push("JFK");
        // Iterative DFS from JFK.
        while (!stack.isEmpty()) {
            PriorityQueue<String> destinations = routes.get(stack.peek());
            // Dead end: this city is the next one at the end of the route.
            if (destinations == null || destinations.isEmpty()) result.add(stack.pop());
            else stack.push(destinations.remove());
        }
        // The result was built backwards.
        Collections.reverse(result);
        return result;
    }
}
