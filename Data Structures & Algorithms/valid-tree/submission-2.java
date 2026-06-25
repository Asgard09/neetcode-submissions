class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i<n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        Set<Integer> visit = new HashSet<>();

        if(hasCycle(graph, 0, -1, visit)) {
            return false;
        }

        if (n != visit.size()) return false;

        return true;
    }

    public boolean hasCycle(List<List<Integer>> graph, int child, int parent, Set<Integer> visit) {
        if(visit.contains(child)) return true;

        visit.add(child);

        for (int neighbor : graph.get(child)) {
            if (neighbor == parent) continue;

            if (hasCycle(graph, neighbor, child, visit)) {
                return true;
            }
        }

        return false;
    }
}
