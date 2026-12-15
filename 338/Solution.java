// LeetCode 338: Counting Bits
// https://leetcode.com/problems/counting-bits/description/?envType=problem-list-v2&envId=dynamic-programming

// my 2dn dp problem and it feels good
class Solution {
    public int[] countBits(int n) {
        int[] ans = new int [n+1];
        ans[0]=0;

        for(int i=1;i<ans.length;i++){
            ans[i] = (i%2==1) ? ans[i/2]+1 : ans[i/2];
        }

        return ans;
    }
}