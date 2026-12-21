// Approach: bulb i ends on only if it is toggled an odd number of times, i.e. i is a perfect square. Answer = floor(sqrt(n)).
// Time: O(1), Space: O(1).
class Solution {
    public int bulbSwitch(int bulbs) {
        return (int) Math.sqrt(bulbs);
    }
}