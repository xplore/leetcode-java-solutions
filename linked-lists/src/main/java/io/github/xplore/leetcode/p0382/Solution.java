package io.github.xplore.leetcode.p0382;

import java.util.*;
import java.math.*;

public class Solution {
 private final ListNode head;
 private final java.util.Random random=new java.util.Random();
 public Solution(ListNode head){this.head=head;}
 public int getRandom(){
  int chosen=head.val,count=0;
  for(ListNode node=head;node!=null;node=node.next)
   if(random.nextInt(++count)==0)chosen=node.val;
  return chosen;
 }
}
