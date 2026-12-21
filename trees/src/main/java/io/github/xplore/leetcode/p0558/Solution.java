package io.github.xplore.leetcode.p0558;

import java.util.*;
import java.math.*;

// Approach: recursion on quad trees. A leaf with value 1 dominates; a leaf with 0 returns the other tree.
// Otherwise combine children and merge into a leaf if all four are equal leaves.
// Time: O(n), Space: O(log n).
public class Solution {
 public Node intersect(Node quadTree1,Node quadTree2) {
  // Leaf of tree 1: 1 wins, 0 means the result is tree 2.
  if(quadTree1.isLeaf)return quadTree1.val?quadTree1:quadTree2;
  if(quadTree2.isLeaf)return quadTree2.val?quadTree2:quadTree1;
  Node node=intersect(quadTree1.topLeft,quadTree2.topLeft);
  Node otherNode=intersect(quadTree1.topRight,quadTree2.topRight);
  Node anotherNode=intersect(quadTree1.bottomLeft,quadTree2.bottomLeft);
  Node thirdNode=intersect(quadTree1.bottomRight,quadTree2.bottomRight);
  // All four children are leaves with the same value: collapse into one leaf.
  if(node.isLeaf && otherNode.isLeaf && anotherNode.isLeaf && thirdNode.isLeaf
    && node.val==otherNode.val && node.val==anotherNode.val && node.val==thirdNode.val)return node;
  quadTree1.topLeft=node;quadTree1.topRight=otherNode;
  quadTree1.bottomLeft=anotherNode;quadTree1.bottomRight=thirdNode;
  return quadTree1;
 }
}
