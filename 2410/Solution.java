// LeetCode 2410: Maximum Matching of Players With Trainers
// https://leetcode.com/problems/maximum-matching-of-players-with-trainers/description/

class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);

        int i=0, j=0;

        // greedy approach
        for(i=0;i<trainers.length;i++){
            if(j<players.length && players[j]<=trainers[i]){
                j++;
            }
        }

        return j;
    }
}

// this question is the same as 455 Assign Cookies