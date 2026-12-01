class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> pointAt = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i ++) {
            pointAt.add(new ArrayList<>()); 
        }
        for (int[] edge : edges) {
            pointAt.get(edge[0]).add(edge[1]);
            pointAt.get(edge[1]).add(edge[0]);
        }
        int res = 0;
        for (int node = 0; node < n; node ++) {
            if (!visited[node]) {
                dfs(pointAt, visited, node);
                res ++; 
            }
        }
        return res; 
        
    }

    private void dfs(List<List<Integer>> pointAt, boolean[] visit, int node) {
        visit[node] = true;
        for (int nei : pointAt.get(node)) {
            if (!visit[nei]) {
                dfs(pointAt, visit, nei);
            }
        }
    }
}
