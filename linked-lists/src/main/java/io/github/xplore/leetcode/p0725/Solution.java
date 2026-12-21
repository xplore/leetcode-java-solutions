package io.github.xplore.leetcode.p0725;

import java.util.*;
import java.math.*;

// Approach: compute the base part size and the number of parts getting one extra node; cut the list into parts as we walk it.
// Time: O(n + k), Space: O(k).
public class Solution {
 public ListNode[] splitListToParts(ListNode head,int partCount) {
  int length=0;for(ListNode node=head;node!=null;node=node.next)length++;
  // First 'extra' parts have base + 1 nodes.
  int base=length/partCount,extra=length%partCount;
  ListNode[] parts=new ListNode[partCount];ListNode current=head;
  for(int index=0;index<partCount;index++){
   parts[index]=current;int size=base+(index<extra?1:0);
   for(int innerIndex=1;innerIndex<size;innerIndex++)current=current.next;
   // Cut the list after this part.
   if(current!=null){ListNode next=current.next;current.next=null;current=next;}
  }
  return parts;
 }
}
