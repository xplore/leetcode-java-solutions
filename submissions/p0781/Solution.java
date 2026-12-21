// Approach: rabbits giving the same answer x can form groups of size x + 1; count the groups needed for each answer.
// Time: O(n), Space: O(1).
class Solution {
    public int numRabbits(int[] answers) {
        int[] remaining = new int[1000];
        int total=0;
        for(int answer:answers) {
            // First rabbit with this answer opens a new group of answer + 1 rabbits.
            if(remaining[answer]==0) { total+=answer+1; remaining[answer]=answer; }
            else remaining[answer]--;
        }
        return total;
    }
}