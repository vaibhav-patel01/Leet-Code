class Solution {
    private int n ;
    private int m; 
    private boolean[][] visited ;
    public int orangesRotting(int[][] grid) {
        n = grid.length; 
        m = grid[0].length; 
        visited = new boolean[n][m]; 
        int count = 0; 
        for(int i= 0; i< n; i++){
            for(int j = 0; j< m ; j++){
                if(grid[i][j] == 2 && !visited[i][j] ){
                    dfs(grid, i, j, 2); 
                }
            }
        }
        int max = 2; 
        for(int i= 0; i< n; i++){
            for(int j = 0; j< m ; j++){
                if(grid[i][j] == 1 ){
                    return -1; 
                }
                max = Math.max(max, grid[i][j]);
            }
        }
        return max-2 ; 
    }
    private void dfs(int[][] grid, int i, int j, int time){
        if(i < 0 || i>= n || j<0 || j>=m){
            return ; 
        }
        if (grid[i][j] > 1 && grid[i][j] < time) return;
        if(grid[i][j] == 0){
            return ;
        }
        grid[i][j] = time; 
        dfs(grid, i, j+1, time+1);
        dfs(grid, i, j-1, time+1);
        dfs(grid, i+1, j, time+1);
        dfs(grid, i-1, j, time+1);
        return ;  
    }
}