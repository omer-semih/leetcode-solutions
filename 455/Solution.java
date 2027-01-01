// LeetCode 455: Assign Cookies
// https://leetcode.com/problems/assign-cookies/description/

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int i=0, j=0;
         
        // greedy approach
        while(i<g.length && j<s.length){
            if(s[j] >= g[i]) i++;
            j++;
        }

        return i;
    }
}

// time complexity is O(nlogn) + O(mlogm) where n = g.length (children) and m = s.length (cookies).
// The while loop takes O(n + m). The sorts dominate, so the loop's O(n + m) is absorbed into the total.