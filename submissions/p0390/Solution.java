class Solution {
 public int lastRemaining(int n) {
  int first=1,step=1;boolean left=true;
  while(n>1){
   if(left || (n&1)!=0)first+=step;
   n>>=1;step<<=1;left=!left;
  }
  return first;
 }
}