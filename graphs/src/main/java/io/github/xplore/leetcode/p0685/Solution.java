package io.github.xplore.leetcode.p0685;

import java.util.*;
import java.math.*;

// Approach: handle two cases. If a node has two parents, remember both candidate edges; then run union-find without the second candidate.
// A cycle means the first candidate is the culprit; no cycle means the second one is.
// Note: written in a compact style on one line.
// Time: O(n), Space: O(n).
public class Solution { public int[] findRedundantDirectedConnection(int[][] edges) { int edgeCount = edges.length; int[] parentEdge = new int[edgeCount + 1]; int firstCandidate = -1, secondCandidate = -1; for (int edgeIndex = 0; edgeIndex < edgeCount; edgeIndex++) { int toNode = edges[edgeIndex][1]; if (parentEdge[toNode] > 0) { firstCandidate = parentEdge[toNode] - 1; secondCandidate = edgeIndex; } else parentEdge[toNode] = edgeIndex + 1; } int[] unionFindParent = new int[edgeCount + 1]; for (int edgeIndex = 0; edgeIndex <= edgeCount; edgeIndex++) unionFindParent[edgeIndex] = edgeIndex; for (int edgeIndex = 0; edgeIndex < edgeCount; edgeIndex++) { if (edgeIndex == secondCandidate) continue; int fromNode = edges[edgeIndex][0], toNode = edges[edgeIndex][1]; while (unionFindParent[fromNode] != fromNode) { unionFindParent[fromNode] = unionFindParent[unionFindParent[fromNode]]; fromNode = unionFindParent[fromNode]; } while (unionFindParent[toNode] != toNode) { unionFindParent[toNode] = unionFindParent[unionFindParent[toNode]]; toNode = unionFindParent[toNode]; } if (fromNode == toNode) return firstCandidate < 0 ? edges[edgeIndex] : edges[firstCandidate]; unionFindParent[toNode] = fromNode; } return edges[secondCandidate]; } }
