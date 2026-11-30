// LeetCode 3898:Find the Degree of Each Vertex
// https://leetcode.com/problems/find-the-degree-of-each-vertex/description/?envType=problem-list-v2&envId=graph

class Solution {
    public int[] findDegrees(int[][] matrix) {
        int[] ans = new int [matrix.length];

        for(int i=0;i<matrix.length;i++) {
            for(int j=0; j<matrix.length; j++) {
                if(matrix[i][j]==1){
                    ans[i]++;
                }
            }
        }

        return ans;
    }
}