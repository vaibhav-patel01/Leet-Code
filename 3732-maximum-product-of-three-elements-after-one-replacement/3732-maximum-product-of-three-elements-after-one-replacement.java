class Solution {
    public long maxProduct(int[] nums) {
        int a = Integer.MIN_VALUE; 
        int b = Integer.MIN_VALUE;
        int k=0, j= 0;  
        for (int i=0; i < nums.length; i++){
            int val = Math.abs(nums[i]); 
            if(val> a){
                b = a; 
                a = val; 
                j=k; 
                k= i; 
            }
            else if(val>b){
                b = val; 
                j = i; 
            }
        }
        long x = (long)nums[k]* nums[j]; 
        if(x < 0 ){
            return x* (-100000);
        }
        return x*100000; 
    }
}