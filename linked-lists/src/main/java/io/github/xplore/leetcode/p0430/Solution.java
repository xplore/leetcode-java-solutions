package io.github.xplore.leetcode.p0430;

import java.util.*;
import java.math.*;

// Approach: for each node with a child list, splice the child list between the node and its next node.
// Time: O(n), Space: O(1).
public class Solution {
 public Node flatten(Node head) {
  for(Node current=head;current!=null;current=current.next){
   if(current.child==null)continue;
   // Find the tail of the child list.
   Node child=current.child,tail=child;
   while(tail.next!=null)tail=tail.next;
   // Connect the child's tail to the old next node, then link the child list after current.
   tail.next=current.next;
   if(current.next!=null)current.next.prev=tail;
   current.next=child;child.prev=current;current.child=null;
  }
  return head;
 }
}
