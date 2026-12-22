class Solution {
    private int n ; 
    private int m; 
    public void solve(char[][] board) {
        n =  board.length; 
        m = board[0].length; 
        for(int i= 0 ; i < n; i++){
            if(board[i][0] == 'O'){
                dfs(board, i, 0);
            }
        }
        for(int i= 0 ; i < n; i++){
            if(board[i][m-1] == 'O'){
                dfs(board, i, m-1);
            }
        }
        for(int i= 0 ; i < m; i++){
            if(board[0][i] == 'O'){
                dfs(board, 0, i);
            }
        }
        for(int i= 0 ; i < m; i++){
            if(board[n-1][i] == 'O'){
                dfs(board, n-1, i);
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0 ; j < m; j++){
                if(board[i][j] == '#'){
                    board[i][j] = 'O'; 
                }
                else if(board[i][j] == 'O'){
                    board[i][j] = 'X'; 
                }
            }
        }
    }
    private void dfs(char[][] board , int i, int j ){
        if(i > n-1 || i < 0 || j> m-1 || j<0){
            return ; 
        }
        if(board[i][j] != 'O'){
            return ; 
        }
        board[i][j] = '#'; 
        dfs(board, i+1, j); 
        dfs(board, i-1, j); 
        dfs(board, i, j+1); 
        dfs(board, i, j-1); 
        return ;
        
    }
}