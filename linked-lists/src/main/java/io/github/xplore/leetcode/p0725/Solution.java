package io.github.xplore.leetcode.p0725;

import java.util.*;
import java.math.*;

public class Solution {
 public ListNode[] splitListToParts(ListNode head,int k) {
  int length=0;for(ListNode node=head;node!=null;node=node.next)length++;
  int base=length/k,extra=length%k;
  ListNode[] parts=new ListNode[k];ListNode current=head;
  for(int i=0;i<k;i++){
   parts[i]=current;int size=base+(i<extra?1:0);
   for(int j=1;j<size;j++)current=current.next;
   if(current!=null){ListNode next=current.next;current.next=null;current=next;}
  }
  return parts;
 }
}
