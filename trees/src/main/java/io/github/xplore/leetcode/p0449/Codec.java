package io.github.xplore.leetcode.p0449;

import java.util.*;
import java.math.*;

public class Codec {
 public String serialize(TreeNode root) {
  if(root==null)return "";
  StringBuilder output=new StringBuilder();
  Deque<TreeNode> stack=new ArrayDeque<>();stack.push(root);
  while(!stack.isEmpty()){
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
  for(int i=1;i<data.length();i++){
   TreeNode node=new TreeNode(data.charAt(i)-1);
   if(node.val<stack.peek().val)stack.peek().left=node;
   else{
    TreeNode parent=stack.pop();
    while(!stack.isEmpty() && node.val>stack.peek().val)parent=stack.pop();
    parent.right=node;
   }
   stack.push(node);
  }
  return root;
 }
}
