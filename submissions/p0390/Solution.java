// Approach: track the first remaining number and the step between numbers; each round halves the count.
// The first number moves when we go left-to-right, or when the count is odd on a right-to-left pass.
// Time: O(log n), Space: O(1).
class Solution {
 public int lastRemaining(int remaining) {
  int first=1,step=1;boolean left=true;
  while(remaining>1){
   if(left || (remaining&1)!=0)first+=step;
   remaining>>=1;step<<=1;left=!left;
  }
  return first;
 }
}