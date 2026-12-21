// Approach: two pointers on [0, sqrt(c)] looking for left^2 + right^2 = c.
// Time: O(sqrt c), Space: O(1).
class Solution {
 public boolean judgeSquareSum(int target) {
  long left=0,right=(long)Math.sqrt(target);
  while(left<=right){
   long sum=left*left+right*right;
   if(sum==target)return true;
   if(sum<target)left++;else right--;
  }
  return false;
 }
}