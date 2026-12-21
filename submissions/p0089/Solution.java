// Approach: the i-th Gray code is i XOR (i >> 1).
// Time: O(2^n), Space: O(2^n).
import java.util.*;
class Solution {
    public List<Integer> grayCode(int bitCount) {
        int size = 1 << bitCount;
        List<Integer> result = new ArrayList<>(size);
        for (int index = 0; index < size; index++) result.add(index ^ (index >>> 1));
        return result;
    }
}