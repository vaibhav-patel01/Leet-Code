class Solution {
    boolean[] visited ; 
    public int findCircleNum(int[][] graph) {
        int n = graph.length; 
        int count =0 ;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for(int i= 0; i< n; i++){
            List<Integer> list = new ArrayList<>();
            for(int j= 0; j < n; j++){
                if(graph[i][j] == 1 && i!= j){
                    list.add(j);
                }
            }
            adj.put(i, list); 
        }
        visited = new boolean[n];
        for (int i =0 ;i< n; i++){
            if(!visited[i]){
                dfs(adj, i); 
                count++; 
            }
        }
        return count; 
    }
    private void dfs(Map<Integer, List<Integer>> adj, int u){
        visited[u] = true; 
        for(int v : adj.get(u)){
            if(!visited[v]){
                dfs(adj, v); 
            }
        }
        return ; 
    }
}