// Approach: the k-th symbol equals the parity of the number of 1 bits in k-1.
// Time: O(1), Space: O(1).
class Solution { public int kthGrammar(int row, int position) { return Integer.bitCount(position-1) & 1; } }