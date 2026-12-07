class Solution {
    int[][] dp; 
    public int maxValue(int[][] events, int k) {
        Arrays.sort(events, 
            (a, b) -> Integer.compare(a[0], b[0])
        ); 
        dp= new int[events.length][k+1]; 
        for(int[] row : dp){
            Arrays.fill(row, -1); 
        }
        return solve(events,0, k);
    }
    private int solve(int[][] events, int i, int k){
        if(k == 0 || i == events.length){
            return 0;
        }
        if(dp[i][k] != -1){
            return dp[i][k]; 
        } 
        int j = i; 
        int h= events.length;
        while(j< h){
            int mid= j+ (h-j)/2; 
            if(events[mid][0]> events[i][1]){
                h= mid; 
            }else{
                j= mid+1; 
            }
        }
        k--; 
        int take = events[i][2] + solve(events, h, k);
        k++;
        int skip = solve(events, i+1, k);
        return dp[i][k]= Math.max(skip, take) ;

    }
}