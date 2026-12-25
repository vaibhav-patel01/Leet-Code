class Solution {
    boolean[] visited ; 
    int n ; 
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        n = rooms.size(); 
        visited = new boolean[n] ;
        dfs(rooms, 0); 
        for(int i = 0; i < n ; i++){
            if(!visited[i]) return false ; 
        }
        return true ; 
    }
    private void dfs(List<List<Integer>> rooms, int u){
        visited[u] = true; 
        for(int v : rooms.get(u)){
            if(!visited[v]){
                dfs(rooms, v); 
            }
        }
        return ; 
    }
}