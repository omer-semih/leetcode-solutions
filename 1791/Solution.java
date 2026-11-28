// LeetCode 1791:Find Center of Star Graph
// https://leetcode.com/problems/find-center-of-star-graph/description/?envType=problem-list-v2&envId=graph


// A center node must be present on every single edge
class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
            return edges[0][0];

        return edges[0][1];
    }
}


/*
class Solution {
    public int findCenter(int[][] edges) {

        Map<Integer, Integer> map = new HashMap<>();
        int largestNode = Integer.MIN_VALUE;


        for(int i=0;i<edges.length;i++) {
            map.put(edges[i][0], map.getOrDefault(edges[i][0], 0) + 1);
            map.put(edges[i][1], map.getOrDefault(edges[i][1], 0) + 1);
            if(edges[i][0] > largestNode) largestNode = edges[i][0];
            if(edges[i][1] > largestNode) largestNode = edges[i][1];
        }

        for (int i=1;i<=largestNode;i++) {
            if(map.get(i) == largestNode - 1) return i;
        }

        return -1;
    }
}
*/