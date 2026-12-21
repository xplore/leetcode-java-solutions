// Approach: reverse the whole array, then reverse the first k and the remaining n-k elements.
// Time: O(n), Space: O(1).
class Solution {
    public void rotate(int[] nums, int steps) {
        // Rotating by the length is the identity.
        steps %= nums.length;
        if (steps == 0) return;
        // Three reversals produce the rotation in place.
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, steps - 1);
        reverse(nums, steps, nums.length - 1);
    }
    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int value = nums[left];
            nums[left++] = nums[right];
            nums[right--] = value;
        }
    }
}