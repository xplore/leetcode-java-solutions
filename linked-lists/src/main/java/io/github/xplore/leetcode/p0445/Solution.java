package io.github.xplore.leetcode.p0445;

import java.util.*;
import java.math.*;

public class Solution {
 public ListNode addTwoNumbers(ListNode l1,ListNode l2) {
  int n=0,m=0;
  for(ListNode p=l1;p!=null;p=p.next)n++;
  for(ListNode p=l2;p!=null;p=p.next)m++;
  ListNode reversed=null;
  while(n>0 || m>0){
   int sum=0;
   if(n>=m){sum+=l1.val;l1=l1.next;}
   if(m>=n){sum+=l2.val;l2=l2.next;}
   if(n>m)n--;else if(m>n)m--;else{n--;m--;}
   ListNode node=new ListNode(sum);node.next=reversed;reversed=node;
  }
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
