class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int[][] directions = {{0,1}, {0,-1},{1,0},{-1,0},{1,1},{-1,-1},{-1,1},{1,-1}};  
        
        int n = grid.length; 
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1; 
        }
        Deque<int[]> queue = new ArrayDeque<>(); 
        queue.offer(new int[]{0,0}); 
        int count  = 1; 
        while(!queue.isEmpty()){
            int size = queue.size(); 
            for(int k = 0; k < size; k++){
                int[] temp = queue.poll();
                if(temp[0] == n-1 && temp[1] == n-1){
                    return count ;
                }
                for(int[] dir : directions ){
                    int i = temp[0] + dir[0];
                    int j = temp[1] + dir[1]; 
                    if(i > n-1 || i < 0 || j > n-1 || j < 0) continue; 
                    if(grid[i][j] == 0){
                        grid[i][j] = 1; 
                        queue.offer(new int[]{i,j});
                    }   
                }
            }
            count++; 
            
        }
        return -1 ; 
    }
}