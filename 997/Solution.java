// LeetCode 997: Find the Town Judge
// https://leetcode.com/problems/find-the-town-judge/description/?envType=problem-list-v2&envId=graph

class Solution {
/*
    Explanation of my algorithm : 
    I first check the edge case: If there is only one person in the town and the trust array is empty, that person is 
    automatically the judge.

    Then we traverse the trust list from start to finish. At each step, we increment the trust count of the trusted person. 
    If someone ends up with n - 1 trusts, they might be the judge, so we mark a flag and store their ID.
    If there is such person, we scan the trust list from start to finish to make sure this candidate doesn't trust anyone. 
    If they don't, they are the judge otherwise return -1.
*/
    public int findJudge(int n, int[][] trust) {
        if(n==1 && trust.length==0) return 1;

        int[] trustCounts = new int [n+1];
        int judge = -1;
        boolean flag=false;

        for(int i=0;i<trust.length;i++) {
            if( (++trustCounts[trust[i][1]]) == n-1) {
                flag = true;
                judge = trust[i][1];
            } 
                
        }
        
        if(flag) {
            for(int i=0;i<trust.length;i++) {
                if(trust[i][0] == judge) return -1;
            }
        }

        return judge;
        
    }
}

/*
Another approach:
trustScore here means incoming-outcoming

class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] trustScores = new int [n+1];

        for(int i=0;i<trust.length;i++){
            trustScores[trust[i][0]]--;
            trustScores[trust[i][1]]++;
        }

        for(int i=1;i<trustScores.length;i++){
            if(trustScores[i]==n-1) return i;
        }

        return -1;
    }
}
*/