// Approach: BFS by levels, tracking the maximum of each level.
// Time: O(n), Space: O(n).
class Solution {
 public List<Integer> largestValues(TreeNode root) {
  List<Integer> result=new ArrayList<>();
  if(root==null)return result;
  Deque<TreeNode> queue=new ArrayDeque<>();queue.offer(root);
  while(!queue.isEmpty()){
   int size=queue.size(),max=Integer.MIN_VALUE;
   for(int index=0;index<size;index++){
    TreeNode node=queue.poll();max=Math.max(max,node.val);
    if(node.left!=null)queue.offer(node.left);
    if(node.right!=null)queue.offer(node.right);
   }
   result.add(max);
  }
  return result;
 }
}