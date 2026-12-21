package io.github.xplore.leetcode.p0449;

import java.util.*;
import java.math.*;

// Approach: preorder traversal; each value is stored as one char (value + 1). Rebuild with a stack using BST ordering.
// Time: O(n), Space: O(n).
public class Codec {
 public String serialize(TreeNode root) {
  if(root==null)return "";
  StringBuilder output=new StringBuilder();
  Deque<TreeNode> stack=new ArrayDeque<>();stack.push(root);
  while(!stack.isEmpty()){
   // Preorder: node, then (via stack) left before right.
   TreeNode node=stack.pop();output.append((char)(node.val+1));
   if(node.right!=null)stack.push(node.right);
   if(node.left!=null)stack.push(node.left);
  }
  return output.toString();
 }
 public TreeNode deserialize(String data) {
  if(data.isEmpty())return null;
  TreeNode root=new TreeNode(data.charAt(0)-1);
  Deque<TreeNode> stack=new ArrayDeque<>();stack.push(root);
  for(int charIndex=1;charIndex<data.length();charIndex++){
   TreeNode node=new TreeNode(data.charAt(charIndex)-1);
   // Smaller than the stack top: it is the left child of the top.
   if(node.val<stack.peek().val)stack.peek().left=node;
   else{
    // Larger: pop ancestors smaller than it; the new node is the right child of the last one popped.
    TreeNode parent=stack.pop();
    while(!stack.isEmpty() && node.val>stack.peek().val)parent=stack.pop();
    parent.right=node;
   }
   stack.push(node);
  }
  return root;
 }
}
