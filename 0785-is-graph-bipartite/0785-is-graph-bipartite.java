class Solution {
    int[] color ; 
    public boolean isBipartite(int[][] graph) {
        Map<Integer, List<Integer>> adj = new HashMap<>(); 
        color = new int[graph.length];
        Arrays.fill(color, -1);
        for(int i= 0; i< graph.length; i++){
            if(color[i] == -1 && !dfs(graph,i, 0 )){
                return false; 
            }
        }
        return true; 
    }
    private boolean dfs(int[][] adj, int u, int currColor){
        color[u] = currColor; 
        int nextColor = (currColor == 0) ? 1 : 0; 
        for(int i =0; i < adj[u].length; i++){
            int v = adj[u][i];
            if(color[v] == currColor){
                return false; 
            }
            if(color[v] == -1 && !dfs(adj, v, nextColor)){
                return false;
            }
            
        }
        return true; 

    }
}