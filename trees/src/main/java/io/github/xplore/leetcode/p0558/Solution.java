package io.github.xplore.leetcode.p0558;

import java.util.*;
import java.math.*;

public class Solution {
 public Node intersect(Node quadTree1,Node quadTree2) {
  if(quadTree1.isLeaf)return quadTree1.val?quadTree1:quadTree2;
  if(quadTree2.isLeaf)return quadTree2.val?quadTree2:quadTree1;
  Node a=intersect(quadTree1.topLeft,quadTree2.topLeft);
  Node b=intersect(quadTree1.topRight,quadTree2.topRight);
  Node c=intersect(quadTree1.bottomLeft,quadTree2.bottomLeft);
  Node d=intersect(quadTree1.bottomRight,quadTree2.bottomRight);
  if(a.isLeaf && b.isLeaf && c.isLeaf && d.isLeaf
    && a.val==b.val && a.val==c.val && a.val==d.val)return a;
  quadTree1.topLeft=a;quadTree1.topRight=b;
  quadTree1.bottomLeft=c;quadTree1.bottomRight=d;
  return quadTree1;
 }
}
