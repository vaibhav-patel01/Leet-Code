class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min= Long.MAX_VALUE;  
        long suffix= 0, sum= 0; 
        int n= nums.length, ans= 0;
        for(int val: nums){
            suffix+= val; 
        }
        for (int  i= 0; i < n; i++){
            sum+= nums[i];
            suffix -= nums[i]; 
            long avg= 0; 
            long avg1= 0;
            if(sum != 0){
                avg= sum/(i+1);
            }
            if(suffix != 0){
                avg1= suffix/ (n-i- 1);
            }
            if(min>  Math.abs(avg- avg1)){
                min= Math.abs(avg- avg1); 
                ans= i; 
            }
        }
        return ans; 
    }
}