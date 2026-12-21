package io.github.xplore.leetcode.p0445;

import java.util.*;
import java.math.*;

// Approach: align the lists by length, add digits front to back into a reversed list (no stack), then reverse again while resolving carries.
// Time: O(n), Space: O(1) extra.
public class Solution {
 public ListNode addTwoNumbers(ListNode firstList,ListNode secondList) {
  // 'size' and 'middle' hold the lengths of the two lists; the longer one starts adding first so digits stay aligned.
  int size=0,middle=0;
  for(ListNode parentNode=firstList;parentNode!=null;parentNode=parentNode.next)size++;
  for(ListNode parentNode=secondList;parentNode!=null;parentNode=parentNode.next)middle++;
  ListNode reversed=null;
  while(size>0 || middle>0){
   // Add digits from the longer list(s) at the current position.
   int sum=0;
   if(size>=middle){sum+=firstList.val;firstList=firstList.next;}
   if(middle>=size){sum+=secondList.val;secondList=secondList.next;}
   if(size>middle)size--;else if(middle>size)middle--;else{size--;middle--;}
   ListNode node=new ListNode(sum);node.next=reversed;reversed=node;
  }
  // Reverse back, applying the carry.
  int carry=0;ListNode result=null;
  while(reversed!=null){
   ListNode next=reversed.next;
   int sum=reversed.val+carry;reversed.val=sum%10;carry=sum/10;
   reversed.next=result;result=reversed;reversed=next;
  }
  if(carry!=0){ListNode node=new ListNode(carry);node.next=result;result=node;}
  return result;
 }
}
