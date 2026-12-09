class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[123][123]; 
        for(char[] row : mappings){
            map[row[0]][row[1]] = true; 
        }
        int i= 0, n = s.length(); 
        int j= 0, m = sub.length(); 
        while(i < n){
            char a = s.charAt(i); 
            char b = sub.charAt(j);
            if(a == b){
                i++;
                j++; 
            }
            else if (a != b){
                if(map[b][a] ){
                    i++;
                    j++;
                }
                else{
                    i = i- j + 1; 
                    j= 0; 
                }
            }
            if(j == m){
                return true; 
            }
        }
        return false ; 
    }
}