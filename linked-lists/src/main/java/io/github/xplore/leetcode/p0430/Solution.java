package io.github.xplore.leetcode.p0430;

import java.util.*;
import java.math.*;

public class Solution {
 public Node flatten(Node head) {
  for(Node current=head;current!=null;current=current.next){
   if(current.child==null)continue;
   Node child=current.child,tail=child;
   while(tail.next!=null)tail=tail.next;
   tail.next=current.next;
   if(current.next!=null)current.next.prev=tail;
   current.next=child;child.prev=current;current.child=null;
  }
  return head;
 }
}
