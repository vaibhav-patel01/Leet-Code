class Solution {
    public int minimumBuckets(String h) {
        int n = h.length();
        int count = 0;
        int i=0 ;
        while(i<n){
            char ch = h.charAt(i);
            if(ch == 'H'){
                if(i+1 < n && h.charAt(i+1) == '.'){
                    count++; 
                    i += 3; 
                }
                else if(i-1 >= 0 && h.charAt(i-1) == '.'){
                    count++; 
                    i++;
                }
                else{
                    return -1; 
                }
            }
            else{
                i++; 
            }
        }
        return count ;
    }

}