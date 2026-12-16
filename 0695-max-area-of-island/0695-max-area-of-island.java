class Solution {
    private int n ; 
    private int m; 
    public int maxAreaOfIsland(int[][] grid) {
        n = grid.length; 
        m = grid[0].length; 
        int ans = 0; 
        for(int i = 0; i< n; i++){
            for(int j = 0; j < m ;j++){
                if(grid[i][j] == 1){
                    ans = Math.max(ans, dfs(grid, i, j)) ; 
                }
            }
        }
        return ans; 
    }
    private int dfs(int[][] grid, int i, int j ){
        if(i < 0 || i>= n || j<0 || j>=m){
            return 0; 
        }
        if(grid[i][j] == 0){
            return 0;
        }
        if(grid[i][j] == 1){
            grid[i][j] = 0; 
        }
        int right =  dfs(grid, i, j+1);
        int left =  dfs(grid, i, j-1);
        int up = dfs(grid, i+1, j);
        int down = dfs(grid, i-1, j);
        return 1 + right+left+up+down; 
    }
}