class Solution {
    public int removeDuplicates(int[] nums) {
        int size = 0;
        for (int value : nums) {
            if (size < 2 || value != nums[size - 2]) nums[size++] = value;
        }
        return size;
    }
}