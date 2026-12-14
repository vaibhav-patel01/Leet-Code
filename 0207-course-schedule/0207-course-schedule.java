class Solution {
    boolean[] visited ;
    public boolean canFinish(int n, int[][] graph) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        visited = new boolean[n];
        boolean[] inRecursion = new boolean[n]; 
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] e : graph) {
            adj.get(e[1]).add(e[0]);
        }
        for(int i= 0; i< n;i++){
            if(!visited[i] && dfs(adj, i, inRecursion)){
                return false ;
            }
        }
        return true; 
    
    }
    private boolean dfs(Map<Integer, List<Integer>> adj, int u , boolean[] inRecursion ){
        visited[u] = true; 
        inRecursion[u] = true; 
        for(int v : adj.get(u)){
            if(!visited[v] && dfs(adj, v, inRecursion)){
                return true; 
            }
            else if(inRecursion[v]){
                return true ;
            }
        }
        inRecursion[u] = false ; 
        return false; 
    }
}