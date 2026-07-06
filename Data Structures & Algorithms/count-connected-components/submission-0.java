class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        boolean[] visited = new boolean[n];

        for (int i = 0; i<n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        int res = 0;
        
        for (int i = 0; i<n; i++) {
            if (!visited[i]) {
                dfs(graph, i, visited);
                res++;
            }
        }

        return res;
    }

    public void dfs(List<List<Integer>> graph, int index, boolean[] visited) {
        if(visited[index]) return;

        visited[index] = true;

        for (int neighbor : graph.get(index)) {
            dfs(graph, neighbor, visited);
        }
    }
}
