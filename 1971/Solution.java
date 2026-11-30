// LeetCode 1971:Find if Path Exists in Graph
// https://leetcode.com/problems/find-if-path-exists-in-graph/description/?envType=problem-list-v2&envId=graph

/*
Explanation of my algorithm : 
Convert the given edge list into an undirected adjacency list using a HashMap, adding edges in both directions (u <-> v).
Then start a DFS from the source vertex to see if the destination vertex is reachable.
*/

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {

        Map<Integer, List<Integer>> adjacencyList = new HashMap<>();

        for(int i=0;i<edges.length;i++){
            adjacencyList.computeIfAbsent(edges[i][0], k -> new ArrayList<>()).add(edges[i][1]);
            adjacencyList.computeIfAbsent(edges[i][1], k -> new ArrayList<>()).add(edges[i][0]);
        }

        // Start DFS from source
        Stack<Integer> stack = new Stack<>();
        stack.push(source);
        Set<Integer> visited = new HashSet<>();

        while(!stack.isEmpty()) {
            int vertex = stack.pop();
            if(!visited.contains(vertex)) {
                visited.add(vertex);
                if(vertex == destination) return true;
                for (int neighbor : adjacencyList.getOrDefault(vertex,Collections.emptyList())) {
                    if(!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }

        return false;
    }
}

// nice solution to view
// https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5052927/beats-100-explained-with-video-c-java-python-js-dfs/?envType=problem-list-v2&envId=graph