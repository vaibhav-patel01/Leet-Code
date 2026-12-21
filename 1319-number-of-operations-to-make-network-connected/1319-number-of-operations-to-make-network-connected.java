class Solution {
    int e ; 
    boolean[] visited ; 
    Map<Integer, List<Integer>> adj; 
    public int makeConnected(int n, int[][] connections) {
        e  = connections.length; 
        adj = new HashMap<>(); 
        visited = new boolean[n] ;
        for(int i = 0; i< n; i++){
            adj.put(i, new ArrayList<>());
        }
        for(int i = 0; i < e; i++){
            adj.get(connections[i][0]).add(connections[i][1]); 
            adj.get(connections[i][1]).add(connections[i][0]); 
        }
        int ans = 0 ;
        int components = 0; 
        if(e < n-1){
            return -1 ;
        }
        for(int i = 0; i < n; i++){
            if(!visited[i]){
                components++; dfs(i);
            }
        }
        return components -1;
    }
    private void dfs(int u){
        visited[u] = true; 
        for(int v : adj.getOrDefault(u, new ArrayList<>())){
            if(!visited[v]){
                dfs(v);
            }
        }
        return ;
    }
}