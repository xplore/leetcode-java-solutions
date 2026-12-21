// Approach: reduce to House Robber over values: points[v] = v * count(v); taking v forbids v-1 and v+1.
// Time: O(n + max), Space: O(max).
class Solution {
 public int deleteAndEarn(int[] nums) {
  int maximum=0;
  for(int value:nums)maximum=Math.max(maximum,value);
  int[] points=new int[maximum+1];
  for(int value:nums)points[value]+=value;
  int previous=0,beforePrevious=0;
  for(int value=1;value<=maximum;value++){
   int best=Math.max(previous,beforePrevious+points[value]);
   beforePrevious=previous;previous=best;
  }
  return previous;
 }
}