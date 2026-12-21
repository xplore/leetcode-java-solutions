package io.github.xplore.leetcode.p0382;

import java.util.*;
import java.math.*;

// Approach: reservoir sampling - the i-th node replaces the chosen one with probability 1/i, so every node ends up equally likely.
// Time: O(n) per call, Space: O(1).
public class Solution {
 private final ListNode head;
 private final java.util.Random random=new java.util.Random();
 public Solution(ListNode head){this.head=head;}
 public int getRandom(){
  int chosen=head.val,count=0;
  for(ListNode node=head;node!=null;node=node.next)
   // Replace the choice with probability 1/count.
   if(random.nextInt(++count)==0)chosen=node.val;
  return chosen;
 }
}
