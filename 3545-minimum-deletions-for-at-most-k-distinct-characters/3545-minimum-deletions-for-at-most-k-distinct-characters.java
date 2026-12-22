class Solution {
    public int minDeletion(String s, int k) {
        int ans =0; 
        int n = s.length(); 
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++; 
        }
        Arrays.sort(freq);
        int i = 25-k;
        while(i != -1 ){
            ans += freq[i]; 
            i--; 
        }
        return ans; 
    }
}